package com.renzien.projectcraft.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.renzien.projectcraft.data.model.UserProfile
import com.renzien.projectcraft.data.repository.AuthRepository
import com.renzien.projectcraft.data.repository.CartStore
import com.renzien.projectcraft.data.repository.ProductRepository
import com.renzien.projectcraft.ui.components.BuyerBottomDock
import com.renzien.projectcraft.ui.components.CraftPrimaryButton
import com.renzien.projectcraft.ui.screens.auth.SignInScreen
import com.renzien.projectcraft.ui.screens.auth.SignUpScreen
import com.renzien.projectcraft.ui.screens.detail.ProductDetailScreen
import com.renzien.projectcraft.ui.screens.explore.ExploreScreen
import com.renzien.projectcraft.ui.screens.home.HomeScreen
import com.renzien.projectcraft.ui.screens.splash.SplashScreen
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate

object Routes {
    const val SPLASH = "splash"
    const val SIGN_IN = "sign_in"
    const val SIGN_UP = "sign_up"
    const val HOME = "home"
    const val EXPLORE = "explore"
    const val DETAIL = "detail/{productId}"
    const val CART_TAB = "cart_tab"
    const val SETTINGS = "settings"

    fun detailRoute(productId: String) = "detail/$productId"
}

@Composable
fun AppNavGraph(
    authRepository: AuthRepository = remember { AuthRepository() },
    productRepository: ProductRepository = remember { ProductRepository() }
) {
    val navController = rememberNavController()
    val startDestination = if (authRepository.isLoggedIn()) Routes.HOME else Routes.SPLASH

    var currentProfile by remember { mutableStateOf<UserProfile?>(null) }
    val products by productRepository.observeActiveProducts().collectAsState(initial = emptyList())
    val cartCount = CartStore.totalCount

    LaunchedEffect(Unit) {
        productRepository.seedInitialProductsIfEmpty()
        currentProfile = authRepository.getCurrentUserProfile()
    }

    val navigateBuyerTab: (String) -> Unit = { target ->
        navController.navigate(target) {
            popUpTo(Routes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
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
                onSignInSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToSignUp = { navController.navigate(Routes.SIGN_UP) }
            )
        }

        composable(Routes.SIGN_UP) {
            SignUpScreen(
                authRepository = authRepository,
                onBackClick = { navController.popBackStack() },
                onSignUpSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToSignIn = { navController.navigate(Routes.SIGN_IN) }
            )
        }

        // Seamless tab dissolve (zero horizontal jerk on bottom dock!)
        composable(
            route = Routes.HOME,
            enterTransition = { fadeIn(tween(240)) },
            exitTransition = { fadeOut(tween(180)) }
        ) {
            LaunchedEffect(Unit) {
                if (currentProfile == null) {
                    currentProfile = authRepository.getCurrentUserProfile()
                }
            }
            val firstName = currentProfile?.fullName?.substringBefore(" ")?.ifBlank { "Maker" } ?: "Maker"
            HomeScreen(
                userFirstName = firstName,
                products = products,
                cartCount = cartCount,
                onSwitchToSeller = { navigateBuyerTab(Routes.SETTINGS) },
                onOpenExplore = { navigateBuyerTab(Routes.EXPLORE) },
                onProductClick = { id -> navController.navigate(Routes.detailRoute(id)) },
                onQuickAddToCart = { product -> CartStore.addProduct(product) },
                onTabSelected = navigateBuyerTab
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
                onTabSelected = navigateBuyerTab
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
                        navigateBuyerTab(Routes.CART_TAB)
                    }
                )
            }
        }

        // Placeholder rapi sementara untuk Step 6 (Cart) & Step 5 (Settings + Seller Studio)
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
                        text = "Full Cart, Address & Checkout coming in Step 6!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmSlate
                    )
                }
                BuyerBottomDock(
                    activeRoute = "cart_tab",
                    cartCount = cartCount,
                    onTabSelected = navigateBuyerTab,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }

        composable(
            route = Routes.SETTINGS,
            enterTransition = { fadeIn(tween(240)) },
            exitTransition = { fadeOut(tween(180)) }
        ) {
            Box(modifier = Modifier.fillMaxSize().background(WarmPorcelain)) {
                Column(
                    modifier = Modifier.align(Alignment.Center).padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Settings & Seller Studio",
                        style = MaterialTheme.typography.headlineMedium,
                        color = EspressoObsidian
                    )
                    Text(
                        text = "Coming next in Step 5!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmSlate
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    CraftPrimaryButton(
                        text = "Sign Out",
                        containerColor = DeepRoastDock,
                        onClick = {
                            authRepository.signOut()
                            currentProfile = null
                            navController.navigate(Routes.SPLASH) {
                                popUpTo(0) { inclusive = true }
                            }
                        }
                    )
                }
                BuyerBottomDock(
                    activeRoute = "settings",
                    cartCount = cartCount,
                    onTabSelected = navigateBuyerTab,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }
    }
}