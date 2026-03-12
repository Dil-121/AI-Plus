package com.aiplus.app.ui.screens.profile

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
import com.aiplus.app.ui.components.PremiumButton
import com.aiplus.app.ui.components.ToolCard
import com.aiplus.app.ui.components.UsageChip
import com.aiplus.app.ui.theme.Dimens

data class ProfileState(val plan: String = "Pro")
sealed interface ProfileEvent { data object Upgrade : ProfileEvent }
class ProfileViewModel : ViewModel() { var state by mutableStateOf(ProfileState()) }

@Composable
fun ProfileScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.SmallSpacing)) {
        Text("👤 User Avatar")
        Text("Current Plan: Pro")
        UsageChip("132 / 500 Credits")
        ToolCard("Quick Action", "Generate Image", onClick = {})
        ToolCard("Shortcut", "Open History", onClick = {})
        PremiumButton("Back", onBack)
    }
}
