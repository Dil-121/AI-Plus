package com.aiplus.app.ui.screens.splash

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay

data class SplashState(val title: String = "AI Plus")
sealed interface SplashEvent { data object Continue : SplashEvent }
class SplashViewModel : ViewModel()

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    LaunchedEffect(Unit) { delay(1200); onContinue() }
    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text("AI Plus")
        Text("Premium AI Suite")
    }
}
