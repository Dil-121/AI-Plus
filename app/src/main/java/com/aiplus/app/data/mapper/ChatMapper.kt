package com.aiplus.app.data.mapper

import com.aiplus.app.core.database.entities.ChatEntity
import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ChatType

fun ChatEntity.toDomain(): Chat = Chat(
    id = id,
    title = title,
    type = ChatType.valueOf(type),
    lastMessagePreview = "",
    updatedAt = updatedAt,
    pinned = pinned
)
