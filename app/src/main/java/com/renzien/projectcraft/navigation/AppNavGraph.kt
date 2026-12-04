package com.renzien.projectcraft.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.data.model.UserProfile
import com.renzien.projectcraft.data.repository.AuthRepository
import com.renzien.projectcraft.data.repository.CartStore
import com.renzien.projectcraft.data.repository.ProductRepository
import com.renzien.projectcraft.ui.components.BuyerBottomDock
import com.renzien.projectcraft.ui.screens.auth.SignInScreen
import com.renzien.projectcraft.ui.screens.auth.SignUpScreen
import com.renzien.projectcraft.ui.screens.detail.ProductDetailScreen
import com.renzien.projectcraft.ui.screens.explore.ExploreScreen
import com.renzien.projectcraft.ui.screens.home.HomeScreen
import com.renzien.projectcraft.ui.screens.seller.ListItemScreen
import com.renzien.projectcraft.ui.screens.seller.ListingLiveScreen
import com.renzien.projectcraft.ui.screens.seller.SellerStudioScreen
import com.renzien.projectcraft.ui.screens.settings.SettingsScreen
import com.renzien.projectcraft.ui.screens.splash.SplashScreen
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

object Routes {
    const val SPLASH = "splash"
    const val SIGN_IN = "sign_in"
    const val SIGN_UP = "sign_up"
    const val HOME = "home"
    const val EXPLORE = "explore"
    const val DETAIL = "detail/{productId}"
    const val CART_TAB = "cart_tab"
    const val SETTINGS = "settings"
    const val SELLER_STUDIO = "seller_studio"
    const val LIST_ITEM = "list_item"
    const val LISTING_LIVE = "listing_live"

    fun detailRoute(productId: String) = "detail/$productId"
}

@Composable
fun AppNavGraph(
    authRepository: AuthRepository = remember { AuthRepository() },
    productRepository: ProductRepository = remember { ProductRepository() }
) {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()
    val startDestination = if (authRepository.isLoggedIn()) Routes.HOME else Routes.SPLASH

    var currentProfile by remember { mutableStateOf<UserProfile?>(null) }
    var isSellerMode by remember { mutableStateOf(false) }
    var lastPublishedProduct by remember { mutableStateOf<CraftProduct?>(null) }

    val products by productRepository.observeActiveProducts().collectAsState(initial = emptyList())
    val uid = currentProfile?.uid ?: authRepository.currentUserId.orEmpty()
    val sellerProducts by remember(uid) {
        if (uid.isNotBlank()) productRepository.observeSellerProducts(uid) else flowOf(emptyList())
    }.collectAsState(initial = emptyList())

    val cartCount = CartStore.totalCount
    val canSwitchRoles = currentProfile?.roleIntent == "both"

    val navigateClean: (String) -> Unit = { target ->
        navController.navigate(target) {
            popUpTo(navController.graph.id) { inclusive = true }
            launchSingleTop = true
        }
    }

    val enterSellerMode: () -> Unit = {
        isSellerMode = true
        scope.launch { authRepository.updateActiveMode("seller") }
        navigateClean(Routes.SELLER_STUDIO)
    }

    val enterBuyerMode: () -> Unit = {
        isSellerMode = false
        scope.launch { authRepository.updateActiveMode("buyer") }
        navigateClean(Routes.HOME)
    }

    val navigateAfterAuth: () -> Unit = {
        scope.launch {
            val loaded = authRepository.getCurrentUserProfile()
            currentProfile = loaded
            val startAsSeller = loaded?.roleIntent == "sell" ||
                    (loaded?.roleIntent == "both" && loaded.activeMode == "seller")
            isSellerMode = startAsSeller
            navigateClean(if (startAsSeller) Routes.SELLER_STUDIO else Routes.HOME)
        }
    }

    LaunchedEffect(Unit) {
        productRepository.seedInitialProductsIfEmpty()
        if (authRepository.isLoggedIn()) {
            val loaded = authRepository.getCurrentUserProfile()
            currentProfile = loaded
            val startAsSeller = loaded?.roleIntent == "sell" ||
                    (loaded?.roleIntent == "both" && loaded.activeMode == "seller")
            isSellerMode = startAsSeller
            if (startAsSeller) {
                navigateClean(Routes.SELLER_STUDIO)
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(320)) + fadeIn(tween(220))
        },
        exitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Left, tween(320)) + fadeOut(tween(180))
        },
        popEnterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(300)) + fadeIn(tween(220))
        },
        popExitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Right, tween(300)) + fadeOut(tween(180))
        }
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onGetStartedClick = { navController.navigate(Routes.SIGN_UP) },
                onSignInClick = { navController.navigate(Routes.SIGN_IN) }
            )
        }

        composable(Routes.SIGN_IN) {
            SignInScreen(
                authRepository = authRepository,
                onBackClick = { navController.popBackStack() },
                onSignInSuccess = navigateAfterAuth,
                onNavigateToSignUp = { navController.navigate(Routes.SIGN_UP) }
            )
        }

        composable(Routes.SIGN_UP) {
            SignUpScreen(
                authRepository = authRepository,
                onBackClick = { navController.popBackStack() },
                onSignUpSuccess = navigateAfterAuth,
                onNavigateToSignIn = { navController.navigate(Routes.SIGN_IN) }
            )
        }

        composable(
            route = Routes.HOME,
            enterTransition = { fadeIn(tween(240)) },
            exitTransition = { fadeOut(tween(180)) }
        ) {
            val firstName = currentProfile?.fullName?.substringBefore(" ")?.ifBlank { "Maker" } ?: "Maker"
            HomeScreen(
                userFirstName = firstName,
                products = products,
                cartCount = cartCount,
                canSwitchToSeller = canSwitchRoles,
                onSwitchToSeller = enterSellerMode,
                onOpenExplore = { navigateClean(Routes.EXPLORE) },
                onProductClick = { id -> navController.navigate(Routes.detailRoute(id)) },
                onQuickAddToCart = { product -> CartStore.addProduct(product) },
                onTabSelected = navigateClean
            )
        }

        composable(
            route = Routes.EXPLORE,
            enterTransition = { fadeIn(tween(240)) },
            exitTransition = { fadeOut(tween(180)) }
        ) {
            ExploreScreen(
                products = products,
                cartCount = cartCount,
                onProductClick = { id -> navController.navigate(Routes.detailRoute(id)) },
                onQuickAddToCart = { product -> CartStore.addProduct(product) },
                onTabSelected = navigateClean
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            val product = products.find { it.id == productId }
            if (product != null) {
                ProductDetailScreen(
                    product = product,
                    onBackClick = { navController.popBackStack() },
                    onAddToCart = { qty, finish ->
                        CartStore.addProduct(product, qty, finish)
                        navigateClean(Routes.CART_TAB)
                    }
                )
            }
        }

        composable(
            route = Routes.SETTINGS,
            enterTransition = { fadeIn(tween(240)) },
            exitTransition = { fadeOut(tween(180)) }
        ) {
            SettingsScreen(
                profile = currentProfile,
                isSellerMode = isSellerMode,
                sellerListingCount = sellerProducts.size,
                cartCount = cartCount,
                onToggleWorkspaceMode = { toSeller ->
                    // Tetap di layar Settings — hanya ganti mode & dock bawah secara mulus!
                    isSellerMode = toSeller
                    scope.launch {
                        authRepository.updateActiveMode(if (toSeller) "seller" else "buyer")
                    }
                },
                onOpenBuyerHome = { navigateClean(Routes.HOME) },
                onOpenSellerStudio = { navigateClean(Routes.SELLER_STUDIO) },
                onAddListingClick = { navController.navigate(Routes.LIST_ITEM) },
                onOpenOrders = { /* Dihubungkan ke Tracking di Step 7 */ },
                onOpenAddresses = { /* Dihubungkan ke Shipping Address di Step 6 */ },
                onSignOut = {
                    authRepository.signOut()
                    currentProfile = null
                    isSellerMode = false
                    CartStore.clear()
                    navigateClean(Routes.SPLASH)
                },
                onTabSelected = navigateClean
            )
        }

        composable(
            route = Routes.SELLER_STUDIO,
            enterTransition = { fadeIn(tween(280)) },
            exitTransition = { fadeOut(tween(200)) }
        ) {
            SellerStudioScreen(
                shopName = currentProfile?.shopName ?: "My Craft Shop",
                sellerProducts = sellerProducts,
                canSwitchToBuyer = canSwitchRoles,
                onSwitchToBuyer = enterBuyerMode,
                onAddListingClick = { navController.navigate(Routes.LIST_ITEM) },
                onOpenOrdersClick = { /* Dihubungkan ke Tracking di Step 7 */ },
                onOpenSettingsClick = { navigateClean(Routes.SETTINGS) }
            )
        }

        composable(
            route = Routes.LIST_ITEM,
            enterTransition = {
                slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Up, tween(340)) + fadeIn(tween(220))
            },
            popExitTransition = {
                slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Down, tween(300)) + fadeOut(tween(180))
            }
        ) {
            ListItemScreen(
                sellerId = uid,
                sellerName = currentProfile?.shopName?.ifBlank { currentProfile?.fullName ?: "Maker" } ?: "Maker",
                productRepository = productRepository,
                onCloseClick = { navController.popBackStack() },
                onPublishSuccess = { savedProduct ->
                    lastPublishedProduct = savedProduct
                    navController.navigate(Routes.LISTING_LIVE) {
                        popUpTo(Routes.LIST_ITEM) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.LISTING_LIVE,
            enterTransition = { fadeIn(tween(300)) },
            exitTransition = { fadeOut(tween(200)) }
        ) {
            ListingLiveScreen(
                product = lastPublishedProduct,
                onViewStudioClick = { navigateClean(Routes.SELLER_STUDIO) },
                onListAnotherClick = {
                    navController.navigate(Routes.LIST_ITEM) {
                        popUpTo(Routes.LISTING_LIVE) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.CART_TAB,
            enterTransition = { fadeIn(tween(240)) },
            exitTransition = { fadeOut(tween(180)) }
        ) {
            Box(modifier = Modifier.fillMaxSize().background(WarmPorcelain)) {
                Column(
                    modifier = Modifier.align(Alignment.Center).padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "My Cart ($cartCount items)",
                        style = MaterialTheme.typography.headlineMedium,
                        color = EspressoObsidian
                    )
                    Text(
                        text = "Full Cart, Address & Checkout coming next in Step 6!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmSlate
                    )
                }
                BuyerBottomDock(
                    activeRoute = "cart_tab",
                    cartCount = cartCount,
                    onTabSelected = navigateClean,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }
    }
}