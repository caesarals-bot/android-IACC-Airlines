package com.ideasprojects.caesar_londono_20250809.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ideasprojects.caesar_londono_20250809.ui.screens.HomeScreen
import com.ideasprojects.caesar_londono_20250809.ui.screens.LoginScreen
import com.ideasprojects.caesar_londono_20250809.ui.screens.PromotionDetailScreen
import com.ideasprojects.caesar_londono_20250809.ui.screens.RegisterScreen
import com.ideasprojects.caesar_londono_20250809.ui.screens.WelcomeScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppScreen.WelcomeScreen.route,
        modifier = modifier
    ) {
        composable(route = AppScreen.WelcomeScreen.route) {
            WelcomeScreen(navController = navController)
        }

        composable(route = AppScreen.LoginScreen.route) {
            LoginScreen(navController = navController)
        }

        composable(route = AppScreen.RegisterScreen.route) {
            RegisterScreen(navController = navController)
        }

        composable(route = AppScreen.HomeScreen.route) {
            HomeScreen(navController = navController)
        }

        composable(
            route = AppScreen.PromotionDetailScreen.route,
            arguments = listOf(navArgument("promotionId") { type = NavType.IntType })
        ) { backStackEntry ->
            // Extraemos el argumento de forma segura
            val promotionId = backStackEntry.arguments?.getInt("promotionId")
            requireNotNull(promotionId) { "El ID de la promoción no puede ser nulo" }
            PromotionDetailScreen(navController = navController, promotionId = promotionId)
        }
    }
}
