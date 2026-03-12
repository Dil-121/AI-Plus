package com.aiplus.app.domain.repository

import com.aiplus.app.core.billing.model.BillingProduct
import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ImageGeneration
import com.aiplus.app.domain.model.Message
import com.aiplus.app.domain.model.SubscriptionPlan
import com.aiplus.app.domain.model.UsageInfo
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun observeChats(): Flow<List<Chat>>
    fun observeMessages(chatId: String): Flow<List<Message>>
    suspend fun sendMessage(chatId: String, message: String)
}

interface HistoryRepository {
    fun observeHistory(): Flow<List<Chat>>
}

interface MediaRepository {
    fun observeRecentImages(): Flow<List<ImageGeneration>>
}

interface SubscriptionRepository {
    fun observeCurrentPlan(): Flow<SubscriptionPlan>
    fun observeProducts(): Flow<List<BillingProduct>>
}

interface SettingsRepository {
    fun observeUsageInfo(): Flow<UsageInfo>
    suspend fun setLastOpenedTab(route: String)
}
