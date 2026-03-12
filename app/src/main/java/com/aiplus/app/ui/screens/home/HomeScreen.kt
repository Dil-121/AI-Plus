package com.aiplus.app.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import com.aiplus.app.data.model.FakeSeedData
import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ImageGeneration
import com.aiplus.app.ui.components.AIPlusTopBar
import com.aiplus.app.ui.components.HistoryItemCard
import com.aiplus.app.ui.components.MediaPreviewCard
import com.aiplus.app.ui.components.ToolCard
import com.aiplus.app.ui.components.UpgradeBanner
import com.aiplus.app.ui.components.UsageChip
import com.aiplus.app.ui.theme.Dimens

data class HomeState(val recentChats: List<Chat> = FakeSeedData.chats, val recentMedia: List<ImageGeneration> = FakeSeedData.images)
sealed interface HomeEvent { data object Upgrade : HomeEvent }
class HomeViewModel : ViewModel() { var state by mutableStateOf(HomeState()) }

@Composable
fun HomeScreen(onOpenChat: () -> Unit, onOpenPaywall: () -> Unit, onOpenMediaResult: () -> Unit) {
    LazyColumn(
        Modifier.fillMaxSize().padding(Dimens.ScreenPadding),
        verticalArrangement = Arrangement.spacedBy(Dimens.MediumSpacing)
    ) {
        item { AIPlusTopBar("AI Plus", "Everything AI in one premium workspace") }
        item { UsageChip("132 / 500 monthly credits") }
        item { UpgradeBanner(onOpenPaywall) }
        item { ToolCard("AI Chat", "Smart responses with context", onOpenChat) }
        item { ToolCard("Generate Image", "Photoreal results in seconds", onOpenMediaResult) }
        item { ToolCard("Generate Video", "Cinematic AI video workflow", onOpenMediaResult) }
        item { AIPlusTopBar("Recent Chats") }
        items(FakeSeedData.chats) { HistoryItemCard(it, onOpenChat) }
        item { AIPlusTopBar("Recent Media") }
        items(FakeSeedData.images) { MediaPreviewCard(it, onOpenMediaResult) }
    }
}
