package com.renzien.projectcraft.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.renzien.projectcraft.data.model.UserProfile
import com.renzien.projectcraft.data.repository.AuthRepository
import com.renzien.projectcraft.ui.components.CraftPrimaryButton
import com.renzien.projectcraft.ui.components.ProjectCraftMark
import com.renzien.projectcraft.ui.screens.auth.SignInScreen
import com.renzien.projectcraft.ui.screens.auth.SignUpScreen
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
}

@Composable
fun AppNavGraph(
    authRepository: AuthRepository = remember { AuthRepository() }
) {
    val navController = rememberNavController()
    val startDestination = if (authRepository.isLoggedIn()) Routes.HOME else Routes.SPLASH

    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(320)
            ) + fadeIn(tween(240))
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(320)
            ) + fadeOut(tween(200))
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(300)
            ) + fadeIn(tween(220))
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(300)
            ) + fadeOut(tween(200))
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

        // Placeholder sementara untuk tes Firebase Auth di Step 3 (diganti penuh di Step 4)
        composable(Routes.HOME) {
            var profile by remember { mutableStateOf<UserProfile?>(null) }
            LaunchedEffect(Unit) {
                profile = authRepository.getCurrentUserProfile()
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(WarmPorcelain)
                    .padding(28.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ProjectCraftMark(size = 84.dp)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Hi, ${profile?.fullName ?: "Maker"}!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = EspressoObsidian
                )
                Text(
                    text = "Firebase Connected · Role: ${profile?.roleIntent ?: "..."}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmSlate
                )
                Spacer(modifier = Modifier.height(28.dp))
                CraftPrimaryButton(
                    text = "Sign Out",
                    containerColor = DeepRoastDock,
                    onClick = {
                        authRepository.signOut()
                        navController.navigate(Routes.SPLASH) {
                            popUpTo(Routes.HOME) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}