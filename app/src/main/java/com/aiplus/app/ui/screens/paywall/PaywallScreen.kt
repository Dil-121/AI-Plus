package com.aiplus.app.ui.screens.paywall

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
import com.aiplus.app.ui.components.PlanCard
import com.aiplus.app.ui.components.PremiumButton
import com.aiplus.app.ui.theme.Dimens

data class PaywallState(val selectedPlanId: String = "ai_plus_pro_monthly")
sealed interface PaywallEvent { data class SelectPlan(val id: String) : PaywallEvent }
class PaywallViewModel : ViewModel() { var state by mutableStateOf(PaywallState()) }

@Composable
fun PaywallScreen(onBack: () -> Unit, onSubscribed: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.MediumSpacing)) {
        Text("Go Premium")
        Text("Unlock full AI Plus power")
        PlanCard("Basic", "$9.99 / month", isPopular = false, onClick = {})
        PlanCard("Pro", "$19.99 / month", isPopular = true, onClick = {})
        PlanCard("Ultra", "$39.99 / month", isPopular = false, onClick = {})
        PremiumButton("Subscribe", onSubscribed)
        PremiumButton("Restore Purchases", onClick = {})
        PremiumButton("Back", onBack)
        Text("Privacy • Terms • Support")
    }
}
