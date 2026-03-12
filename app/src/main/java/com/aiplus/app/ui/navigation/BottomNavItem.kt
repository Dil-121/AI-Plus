package com.aiplus.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material3.Icon

data class BottomNavItem(
    val label: String,
    val route: String,
    val imageVector: ImageVector
) {
    @Composable
    fun icon() = Icon(imageVector = imageVector, contentDescription = label)

    companion object {
        fun defaultItems() = listOf(
            BottomNavItem("Home", Routes.Home.route, Icons.Outlined.Home),
            BottomNavItem("History", Routes.History.route, Icons.Outlined.History),
            BottomNavItem("Tools", Routes.Tools.route, Icons.Outlined.Tune),
            BottomNavItem("Settings", Routes.Settings.route, Icons.Outlined.Settings)
        )
    }
}
