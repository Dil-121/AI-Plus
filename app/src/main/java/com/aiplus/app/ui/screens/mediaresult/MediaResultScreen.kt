package com.aiplus.app.ui.screens.mediaresult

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

data class MediaResultState(val prompt: String = "Cinematic city skyline at sunset")
sealed interface MediaResultEvent { data object Retry : MediaResultEvent }
class MediaResultViewModel : ViewModel() { var state by mutableStateOf(MediaResultState()) }

@Composable
fun MediaResultScreen(onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.MediumSpacing)) {
        Text("Media Preview")
        Text("Result is ready")
        PremiumButton("Save", onClick = {})
        PremiumButton("Share", onClick = {})
        PremiumButton("Retry", onClick = {})
        PremiumButton("Back", onBack)
    }
}
