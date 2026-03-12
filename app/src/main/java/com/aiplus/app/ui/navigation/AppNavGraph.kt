package com.aiplus.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aiplus.app.ui.screens.chat.ChatScreen
import com.aiplus.app.ui.screens.history.HistoryScreen
import com.aiplus.app.ui.screens.home.HomeScreen
import com.aiplus.app.ui.screens.mediaresult.MediaResultScreen
import com.aiplus.app.ui.screens.onboarding.OnboardingScreen
import com.aiplus.app.ui.screens.paywall.PaywallScreen
import com.aiplus.app.ui.screens.profile.ProfileScreen
import com.aiplus.app.ui.screens.settings.SettingsScreen
import com.aiplus.app.ui.screens.splash.SplashScreen
import com.aiplus.app.ui.screens.tools.ToolsScreen

@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = Routes.Splash.route, modifier = modifier) {
        composable(Routes.Splash.route) {
            SplashScreen(onContinue = { navController.navigate(Routes.Onboarding.route) { popUpTo(Routes.Splash.route) { inclusive = true } } })
        }
        composable(Routes.Onboarding.route) {
            OnboardingScreen(onFinish = { navController.navigate(Routes.Paywall.route) { popUpTo(Routes.Onboarding.route) { inclusive = true } } })
        }
        composable(Routes.Paywall.route) {
            PaywallScreen(onBack = { navController.popBackStack() }, onSubscribed = { navController.navigate(Routes.Home.route) { popUpTo(0) } })
        }
        composable(Routes.Home.route) {
            HomeScreen(
                onOpenChat = { navController.navigate(Routes.Chat.route) },
                onOpenPaywall = { navController.navigate(Routes.Paywall.route) },
                onOpenMediaResult = { navController.navigate(Routes.MediaResult.route) }
            )
        }
        composable(Routes.History.route) {
            HistoryScreen(onOpenChat = { navController.navigate(Routes.Chat.route) })
        }
        composable(Routes.Tools.route) {
            ToolsScreen(onOpenMediaResult = { navController.navigate(Routes.MediaResult.route) }, onOpenChat = { navController.navigate(Routes.Chat.route) })
        }
        composable(Routes.Settings.route) {
            SettingsScreen(onOpenPaywall = { navController.navigate(Routes.Paywall.route) }, onOpenProfile = { navController.navigate(Routes.Profile.route) })
        }
        composable(Routes.Chat.route) { ChatScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.Profile.route) { ProfileScreen(onBack = { navController.popBackStack() }) }
        composable(Routes.MediaResult.route) { MediaResultScreen(onBack = { navController.popBackStack() }) }
    }
}
