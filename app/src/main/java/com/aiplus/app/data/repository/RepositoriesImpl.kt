package com.aiplus.app.data.repository

import com.aiplus.app.core.billing.BillingManager
import com.aiplus.app.core.billing.model.BillingProduct
import com.aiplus.app.core.datastore.AppPreferencesDataSource
import com.aiplus.app.data.model.FakeSeedData
import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ImageGeneration
import com.aiplus.app.domain.model.Message
import com.aiplus.app.domain.model.SubscriptionPlan
import com.aiplus.app.domain.model.UsageInfo
import com.aiplus.app.domain.repository.ChatRepository
import com.aiplus.app.domain.repository.HistoryRepository
import com.aiplus.app.domain.repository.MediaRepository
import com.aiplus.app.domain.repository.SettingsRepository
import com.aiplus.app.domain.repository.SubscriptionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

class ChatRepositoryImpl : ChatRepository {
    private val chats = MutableStateFlow(FakeSeedData.chats)
    private val messages = MutableStateFlow(FakeSeedData.messages)

    override fun observeChats(): Flow<List<Chat>> = chats.asStateFlow()

    override fun observeMessages(chatId: String): Flow<List<Message>> =
        messages.asStateFlow().map { list -> list.filter { it.chatId == chatId } }

    override suspend fun sendMessage(chatId: String, message: String) {
        messages.value = messages.value + Message(
            id = "user_${messages.value.size}",
            chatId = chatId,
            role = com.aiplus.app.domain.model.MessageRole.USER,
            text = message,
            createdAt = System.currentTimeMillis()
        )
    }
}

class HistoryRepositoryImpl(private val chatRepository: ChatRepository) : HistoryRepository {
    override fun observeHistory(): Flow<List<Chat>> = chatRepository.observeChats()
}

class MediaRepositoryImpl : MediaRepository {
    override fun observeRecentImages(): Flow<List<ImageGeneration>> = MutableStateFlow(FakeSeedData.images)
}

class SubscriptionRepositoryImpl(private val billingManager: BillingManager) : SubscriptionRepository {
    private val plan = MutableStateFlow(SubscriptionPlan.PRO)

    init {
        billingManager.loadProducts()
    }

    override fun observeCurrentPlan(): Flow<SubscriptionPlan> = plan

    override fun observeProducts(): Flow<List<BillingProduct>> = billingManager.products
}

class SettingsRepositoryImpl(
    private val preferencesDataSource: AppPreferencesDataSource
) : SettingsRepository {
    override fun observeUsageInfo(): Flow<UsageInfo> = MutableStateFlow(FakeSeedData.usage)

    override suspend fun setLastOpenedTab(route: String) {
        preferencesDataSource.setLastOpenedTab(route)
    }
}
