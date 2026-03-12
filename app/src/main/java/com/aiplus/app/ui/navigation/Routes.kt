package com.aiplus.app.ui.navigation

sealed class Routes(val route: String) {
    data object Splash : Routes("splash")
    data object Onboarding : Routes("onboarding")
    data object Paywall : Routes("paywall")
    data object Home : Routes("home")
    data object Chat : Routes("chat")
    data object History : Routes("history")
    data object Tools : Routes("tools")
    data object Settings : Routes("settings")
    data object Profile : Routes("profile")
    data object MediaResult : Routes("media_result")
}
