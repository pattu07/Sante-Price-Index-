package com.sante.priceindex.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sante.priceindex.ui.screens.CalculatorScreen
import com.sante.priceindex.ui.screens.DashboardScreen
import com.sante.priceindex.ui.screens.DigitalPriceBoardScreen
import com.sante.priceindex.ui.screens.MandiPricesScreen
import com.sante.priceindex.ui.screens.ReportsScreen
import com.sante.priceindex.ui.screens.SplashScreen
import com.sante.priceindex.ui.screens.TrendsScreen

object Routes {
    const val Splash = "splash"
    const val Dashboard = "dashboard"
    const val MandiPrices = "mandi_prices"
    const val Calculator = "calculator"
    const val PriceBoard = "price_board"
    const val Trends = "trends"
    const val Reports = "reports"
}

@Composable
fun SanteNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen {
                navController.navigate(Routes.Dashboard) {
                    popUpTo(Routes.Splash) { inclusive = true }
                }
            }
        }
        composable(Routes.Dashboard) {
            DashboardScreen(onNavigate = navController::navigate)
        }
        composable(Routes.MandiPrices) {
            MandiPricesScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Calculator) {
            CalculatorScreen(onBack = navController::popBackStack)
        }
        composable(Routes.PriceBoard) {
            DigitalPriceBoardScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Trends) {
            TrendsScreen(onBack = navController::popBackStack)
        }
        composable(Routes.Reports) {
            ReportsScreen(onBack = navController::popBackStack)
        }
    }
}
