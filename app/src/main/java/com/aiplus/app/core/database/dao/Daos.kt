package com.aiplus.app.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import com.aiplus.app.core.database.entities.AttachmentEntity
import com.aiplus.app.core.database.entities.ChatEntity
import com.aiplus.app.core.database.entities.GenerationEntity
import com.aiplus.app.core.database.entities.MessageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChatDao {
    @Query("SELECT * FROM chats ORDER BY updatedAt DESC")
    fun observeChats(): Flow<List<ChatEntity>>
}

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE chatId = :chatId ORDER BY createdAt ASC")
    fun observeMessages(chatId: String): Flow<List<MessageEntity>>
}

@Dao
interface AttachmentDao {
    @Query("SELECT * FROM attachments WHERE messageId = :messageId")
    fun observeAttachments(messageId: String): Flow<List<AttachmentEntity>>
}

@Dao
interface GenerationDao {
    @Query("SELECT * FROM generations ORDER BY createdAt DESC")
    fun observeGenerations(): Flow<List<GenerationEntity>>
}
