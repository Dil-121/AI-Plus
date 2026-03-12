package com.aiplus.app.ui.screens.onboarding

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
import com.aiplus.app.ui.theme.Dimens

data class OnboardingState(val page: Int = 0)
sealed interface OnboardingEvent { data object Continue : OnboardingEvent }
class OnboardingViewModel : ViewModel() { var state by mutableStateOf(OnboardingState()) }

@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.MediumSpacing)) {
        Text("Welcome to AI Plus")
        Text("Chat, generate images/videos, and boost photos with premium speed.")
        PremiumButton(text = "Continue", onClick = onFinish)
    }
}
