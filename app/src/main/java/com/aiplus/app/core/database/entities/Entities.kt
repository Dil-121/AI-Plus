package com.aiplus.app.core.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chats")
data class ChatEntity(
    @PrimaryKey val id: String,
    val title: String,
    val type: String,
    val updatedAt: Long,
    val pinned: Boolean
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val chatId: String,
    val role: String,
    val text: String,
    val createdAt: Long
)

@Entity(tableName = "attachments")
data class AttachmentEntity(
    @PrimaryKey val id: String,
    val messageId: String,
    val type: String,
    val url: String
)

@Entity(tableName = "generations")
data class GenerationEntity(
    @PrimaryKey val id: String,
    val prompt: String,
    val outputUrl: String,
    val kind: String,
    val createdAt: Long
)
