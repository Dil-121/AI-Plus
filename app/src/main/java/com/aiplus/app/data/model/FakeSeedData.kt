package com.aiplus.app.data.model

import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ChatType
import com.aiplus.app.domain.model.ImageGeneration
import com.aiplus.app.domain.model.Message
import com.aiplus.app.domain.model.MessageRole
import com.aiplus.app.domain.model.UsageInfo

object FakeSeedData {
    val usage = UsageInfo(usedCredits = 132, monthlyLimit = 500, chatsCount = 54, mediaGenerationsCount = 24)

    val chats = listOf(
        Chat("1", "Marketing prompt ideas", ChatType.CHAT, "Let's optimize campaign hooks", System.currentTimeMillis()),
        Chat("2", "Background remover", ChatType.PHOTO_TOOL, "Upload your product shot", System.currentTimeMillis() - 10_000, true),
        Chat("3", "Image style exploration", ChatType.IMAGE, "Try a cinematic style", System.currentTimeMillis() - 20_000)
    )

    val messages = listOf(
        Message("m1", "1", MessageRole.USER, "Give me 5 premium ad hooks.", createdAt = System.currentTimeMillis() - 3_000),
        Message("m2", "1", MessageRole.ASSISTANT, "Here are five high-converting hooks...", createdAt = System.currentTimeMillis() - 1_000)
    )

    val images = listOf(
        ImageGeneration("g1", "Neo noir city", "", System.currentTimeMillis()),
        ImageGeneration("g2", "Luxury skincare ad", "", System.currentTimeMillis() - 10_000)
    )
}
