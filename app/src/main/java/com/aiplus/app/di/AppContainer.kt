package com.aiplus.app.di

import android.content.Context
import com.aiplus.app.core.billing.BillingManager
import com.aiplus.app.core.billing.PlaceholderPurchaseVerifier
import com.aiplus.app.core.billing.PurchaseVerifier
import com.aiplus.app.core.datastore.AppPreferencesDataSource
import com.aiplus.app.data.repository.ChatRepositoryImpl
import com.aiplus.app.data.repository.HistoryRepositoryImpl
import com.aiplus.app.data.repository.MediaRepositoryImpl
import com.aiplus.app.data.repository.SettingsRepositoryImpl
import com.aiplus.app.data.repository.SubscriptionRepositoryImpl
import com.aiplus.app.domain.repository.ChatRepository
import com.aiplus.app.domain.repository.HistoryRepository
import com.aiplus.app.domain.repository.MediaRepository
import com.aiplus.app.domain.repository.SettingsRepository
import com.aiplus.app.domain.repository.SubscriptionRepository
import com.aiplus.app.domain.usecase.ObserveHomeDataUseCase

class AppContainer(context: Context) {
    private val billingManager = BillingManager(context)
    private val preferences = AppPreferencesDataSource()

    val chatRepository: ChatRepository = ChatRepositoryImpl()
    val historyRepository: HistoryRepository = HistoryRepositoryImpl(chatRepository)
    val mediaRepository: MediaRepository = MediaRepositoryImpl()
    val subscriptionRepository: SubscriptionRepository = SubscriptionRepositoryImpl(billingManager)
    val settingsRepository: SettingsRepository = SettingsRepositoryImpl(preferences)
    val purchaseVerifier: PurchaseVerifier = PlaceholderPurchaseVerifier()

    val observeHomeDataUseCase = ObserveHomeDataUseCase(
        settingsRepository = settingsRepository,
        subscriptionRepository = subscriptionRepository,
        chatRepository = chatRepository,
        mediaRepository = mediaRepository
    )
}
