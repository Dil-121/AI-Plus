package com.aiplus.app.ui.screens.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import com.aiplus.app.data.model.FakeSeedData
import com.aiplus.app.domain.model.Message
import com.aiplus.app.domain.model.MessageRole
import com.aiplus.app.ui.components.AIPlusTopBar
import com.aiplus.app.ui.components.AiMessageBubble
import com.aiplus.app.ui.components.ChatInputBar
import com.aiplus.app.ui.components.PremiumButton
import com.aiplus.app.ui.components.UserMessageBubble
import com.aiplus.app.ui.theme.Dimens

data class ChatState(val messages: List<Message> = FakeSeedData.messages, val input: String = "")
sealed interface ChatEvent { data class InputChanged(val value: String) : ChatEvent; data object Send : ChatEvent }
class ChatViewModel : ViewModel() {
    var state by mutableStateOf(ChatState())
    fun onEvent(event: ChatEvent) {
        when (event) {
            is ChatEvent.InputChanged -> state = state.copy(input = event.value)
            ChatEvent.Send -> if (state.input.isNotBlank()) {
                state = state.copy(messages = state.messages + Message("temp", "1", MessageRole.USER, state.input, createdAt = System.currentTimeMillis()), input = "")
            }
        }
    }
}

@Composable
fun ChatScreen(onBack: () -> Unit, viewModel: ChatViewModel = ChatViewModel()) {
    val state = viewModel.state
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding), verticalArrangement = Arrangement.spacedBy(Dimens.MediumSpacing)) {
        AIPlusTopBar("AI Chat", "Ask anything")
        PremiumButton("Back", onBack)
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Dimens.SmallSpacing)) {
            items(state.messages) {
                if (it.role == MessageRole.USER) UserMessageBubble(it) else AiMessageBubble(it)
            }
            item { AiMessageBubble(Message("regen","1", MessageRole.ASSISTANT, "Need another version? Tap regenerate.", createdAt = 0)) }
        }
        ChatInputBar(value = state.input, onValueChange = { viewModel.onEvent(ChatEvent.InputChanged(it)) }, onSend = { viewModel.onEvent(ChatEvent.Send) })
    }
}
