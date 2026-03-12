package com.aiplus.app.ui.screens.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import com.aiplus.app.data.model.FakeSeedData
import com.aiplus.app.domain.model.Chat
import com.aiplus.app.ui.components.EmptyStateView
import com.aiplus.app.ui.components.HistoryItemCard
import com.aiplus.app.ui.theme.Dimens

data class HistoryState(val query: String = "", val chats: List<Chat> = FakeSeedData.chats)
sealed interface HistoryEvent { data class QueryChanged(val value: String) : HistoryEvent }
class HistoryViewModel : ViewModel() { var state by mutableStateOf(HistoryState()) }

@Composable
fun HistoryScreen(onOpenChat: () -> Unit, viewModel: HistoryViewModel = HistoryViewModel()) {
    val state = viewModel.state
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.MediumSpacing)) {
        OutlinedTextField(value = state.query, onValueChange = {}, modifier = Modifier.fillMaxWidth(), label = { Text("Search history") })
        if (state.chats.isEmpty()) EmptyStateView("No chats yet", "Start your first premium conversation.") else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(Dimens.SmallSpacing)) {
                item { Text("Pinned") }
                items(state.chats.filter { it.pinned }) { HistoryItemCard(it, onOpenChat) }
                item { Text("Recent") }
                items(state.chats.filterNot { it.pinned }) { HistoryItemCard(it, onOpenChat) }
            }
        }
    }
}
