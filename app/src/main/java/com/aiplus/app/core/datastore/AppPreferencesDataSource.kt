package com.aiplus.app.core.datastore

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class AppPreferencesDataSource {
    private val language = MutableStateFlow("en")
    private val theme = MutableStateFlow("dark")
    private val onboardingCompleted = MutableStateFlow(false)
    private val usageCache = MutableStateFlow("{}")
    private val selectedPlan = MutableStateFlow("FREE")
    private val lastOpenedTab = MutableStateFlow("home")

    fun observeLanguage(): Flow<String> = language
    fun observeTheme(): Flow<String> = theme
    fun observeOnboardingCompleted(): Flow<Boolean> = onboardingCompleted
    fun observeUsageCache(): Flow<String> = usageCache
    fun observeSelectedPlan(): Flow<String> = selectedPlan
    fun observeLastOpenedTab(): Flow<String> = lastOpenedTab

    suspend fun setLastOpenedTab(route: String) { lastOpenedTab.emit(route) }
}
