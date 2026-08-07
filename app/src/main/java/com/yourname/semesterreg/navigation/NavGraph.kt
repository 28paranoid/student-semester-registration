package com.yourname.semesterreg.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yourname.semesterreg.ui.screens.ConfirmationScreen
import com.yourname.semesterreg.ui.screens.HistoryScreen
import com.yourname.semesterreg.ui.screens.HomeScreen
import com.yourname.semesterreg.ui.screens.LoginScreen
import com.yourname.semesterreg.ui.screens.ProfileScreen
import com.yourname.semesterreg.ui.screens.RegistrationFormScreen
import com.yourname.semesterreg.ui.screens.SettingsScreen
import com.yourname.semesterreg.ui.screens.SplashScreen
import com.yourname.semesterreg.viewmodel.RegistrationViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    // Shared ViewModel scoped to the NavGraph's lifetime
    val viewModel: RegistrationViewModel = viewModel()

    NavHost(
        navController = navController, 
        startDestination = "splash",
        enterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(500)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(500)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(500)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(500)
            )
        }
    ) {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("home") {
            HomeScreen(navController, viewModel)
        }
        composable("form",
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Up,
                    animationSpec = tween(500)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Down,
                    animationSpec = tween(500)
                )
            }
        ) {
            RegistrationFormScreen(navController, viewModel)
        }
        composable("confirmation") {
            ConfirmationScreen(navController)
        }
        composable("history") {
            HistoryScreen(navController, viewModel)
        }
        composable("profile") {
            ProfileScreen(navController)
        }
        composable("settings") {
            SettingsScreen(navController)
        }
    }
}
