package com.aiplus.app.domain.model

data class Chat(
    val id: String,
    val title: String,
    val type: ChatType,
    val lastMessagePreview: String,
    val updatedAt: Long,
    val pinned: Boolean = false
)

data class Message(
    val id: String,
    val chatId: String,
    val role: MessageRole,
    val text: String,
    val attachments: List<Attachment> = emptyList(),
    val createdAt: Long
)

data class Attachment(
    val id: String,
    val type: AttachmentType,
    val url: String,
    val thumbnailUrl: String? = null
)

data class UsageInfo(
    val usedCredits: Int,
    val monthlyLimit: Int,
    val chatsCount: Int,
    val mediaGenerationsCount: Int
)

data class UserSubscription(
    val plan: SubscriptionPlan,
    val isActive: Boolean,
    val renewalTimeMillis: Long? = null,
    val features: List<PlanFeature> = emptyList()
)

data class PlanFeature(
    val title: String,
    val description: String
)

data class ImageGeneration(
    val id: String,
    val prompt: String,
    val outputUrl: String,
    val createdAt: Long
)

data class VideoGeneration(
    val id: String,
    val prompt: String,
    val outputUrl: String,
    val durationSeconds: Int,
    val createdAt: Long
)
