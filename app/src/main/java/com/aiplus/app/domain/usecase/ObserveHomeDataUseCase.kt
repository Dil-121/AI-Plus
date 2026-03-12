package com.aiplus.app.domain.usecase

import com.aiplus.app.domain.model.Chat
import com.aiplus.app.domain.model.ImageGeneration
import com.aiplus.app.domain.model.SubscriptionPlan
import com.aiplus.app.domain.model.UsageInfo
import com.aiplus.app.domain.repository.ChatRepository
import com.aiplus.app.domain.repository.MediaRepository
import com.aiplus.app.domain.repository.SettingsRepository
import com.aiplus.app.domain.repository.SubscriptionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

data class HomeData(
    val usageInfo: UsageInfo,
    val plan: SubscriptionPlan,
    val recentChats: List<Chat>,
    val recentImages: List<ImageGeneration>
)

class ObserveHomeDataUseCase(
    private val settingsRepository: SettingsRepository,
    private val subscriptionRepository: SubscriptionRepository,
    private val chatRepository: ChatRepository,
    private val mediaRepository: MediaRepository
) {
    operator fun invoke(): Flow<HomeData> = combine(
        settingsRepository.observeUsageInfo(),
        subscriptionRepository.observeCurrentPlan(),
        chatRepository.observeChats(),
        mediaRepository.observeRecentImages()
    ) { usage, plan, chats, images ->
        HomeData(usage, plan, chats.take(3), images.take(4))
    }
}
