package com.aiplus.app.ui.screens.tools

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
import com.aiplus.app.ui.components.ToolCard
import com.aiplus.app.ui.theme.Dimens

data class ToolsState(val tools: List<String> = listOf("AI Chat", "Generate Image", "Generate Video", "Remove Background", "Enhance Photo", "Upscale Photo", "Relight Photo", "Object Remove"))
sealed interface ToolsEvent { data class OpenTool(val name: String) : ToolsEvent }
class ToolsViewModel : ViewModel() { var state by mutableStateOf(ToolsState()) }

@Composable
fun ToolsScreen(onOpenMediaResult: () -> Unit, onOpenChat: () -> Unit, viewModel: ToolsViewModel = ToolsViewModel()) {
    Column(Modifier.fillMaxSize().padding(Dimens.ScreenPadding)) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Dimens.SmallSpacing)) {
            items(viewModel.state.tools) { tool ->
                ToolCard(tool, "Premium workflow", onClick = {
                    if (tool == "AI Chat") onOpenChat() else onOpenMediaResult()
                })
            }
        }
    }
}
