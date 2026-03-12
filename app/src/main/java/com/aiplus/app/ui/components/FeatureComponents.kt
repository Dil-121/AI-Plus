package com.aiplus.app.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ImageGeneration
import com.aiplus.app.ui.theme.CardBorder

@Composable
fun ToolCard(title: String, description: String, onClick: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .border(1.dp, CardBorder, RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(description, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun HistoryItemCard(chat: Chat, onClick: () -> Unit) = ToolCard(chat.title, chat.lastMessagePreview, onClick)

@Composable
fun PlanCard(title: String, price: String, isPopular: Boolean, onClick: () -> Unit) {
    ToolCard(title = if (isPopular) "$title • Most Popular" else title, description = price, onClick = onClick)
}

@Composable
fun UpgradeBanner(onClick: () -> Unit) {
    ToolCard("Unlock AI Plus Pro", "Higher limits, faster generations, and premium tools.", onClick)
}

@Composable
fun EmptyStateView(title: String, subtitle: String) {
    Column(Modifier.fillMaxWidth().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(subtitle, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun LimitReachedSheet(onUpgrade: () -> Unit) = UpgradeBanner(onUpgrade)

@Composable
fun MediaPreviewCard(item: ImageGeneration, onOpen: () -> Unit) {
    ToolCard(title = item.prompt, description = "Generated media", onClick = onOpen)
}
