package com.aiplus.app.ui.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import com.aiplus.app.ui.components.ToolCard
import com.aiplus.app.ui.theme.Dimens

data class SettingsState(val theme: String = "Dark")
sealed interface SettingsEvent { data class SelectTheme(val value: String) : SettingsEvent }
class SettingsViewModel : ViewModel() { var state by mutableStateOf(SettingsState()) }

@Composable
fun SettingsScreen(onOpenPaywall: () -> Unit, onOpenProfile: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.SmallSpacing)) {
        ToolCard("Language", "English", onClick = {})
        ToolCard("Theme", "Dark", onClick = {})
        ToolCard("Manage Subscription", "Open plans", onClick = onOpenPaywall)
        ToolCard("Restore Purchases", "Recover premium", onClick = {})
        ToolCard("Privacy Policy", "Read details", onClick = {})
        ToolCard("Terms", "Terms of service", onClick = {})
        ToolCard("Support", "Contact us", onClick = {})
        ToolCard("Clear Cache", "Free local storage", onClick = {})
        ToolCard("Profile", "Open profile", onClick = onOpenProfile)
        Text("App Version 1.0.0")
    }
}
