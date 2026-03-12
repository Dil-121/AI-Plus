package com.aiplus.app.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.aiplus.app.core.database.dao.AttachmentDao
import com.aiplus.app.core.database.dao.ChatDao
import com.aiplus.app.core.database.dao.GenerationDao
import com.aiplus.app.core.database.dao.MessageDao
import com.aiplus.app.core.database.entities.AttachmentEntity
import com.aiplus.app.core.database.entities.ChatEntity
import com.aiplus.app.core.database.entities.GenerationEntity
import com.aiplus.app.core.database.entities.MessageEntity

@Database(
    entities = [ChatEntity::class, MessageEntity::class, AttachmentEntity::class, GenerationEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun chatDao(): ChatDao
    abstract fun messageDao(): MessageDao
    abstract fun attachmentDao(): AttachmentDao
    abstract fun generationDao(): GenerationDao
}
