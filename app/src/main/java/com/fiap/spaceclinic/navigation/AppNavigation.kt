package com.fiap.spaceclinic.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fiap.spaceclinic.ui.screens.HomeScreen
import com.fiap.spaceclinic.ui.screens.NotificationsScreen
import com.fiap.spaceclinic.ui.screens.SplashScreen
import com.fiap.spaceclinic.ui.screens.ExamsScreen
import com.fiap.spaceclinic.ui.screens.ConsultationsScreen
import com.fiap.spaceclinic.ui.screens.IntroducaoScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute
    ) {

        composable<SplashRoute> {
            SplashScreen(
                onNavigateToIntroducao = {
                    navController.navigate(IntroducaoRoute) {
                        popUpTo(SplashRoute) {
                            inclusive = false
                        }
                    }
                }
            )
        }

        composable<IntroducaoRoute> {
            IntroducaoScreen(
                onNavigateToHome = {
                    navController.navigate(HomeRoute)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<HomeRoute> {
            HomeScreen(
                onNotificationsClick = {
                    navController.navigate(NotificationsRoute)
                },
                onExamsClick = {
                    navController.navigate(ExamsRoute)
                },
                onConsultationsClick = {
                    navController.navigate(ConsultationsRoute)
                }
            )
        }

        composable<NotificationsRoute> {
            NotificationsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<ExamsRoute> {
            ExamsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<ConsultationsRoute> {
            ConsultationsScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

    }
}