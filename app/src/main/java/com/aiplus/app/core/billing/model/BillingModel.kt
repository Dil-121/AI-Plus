package com.aiplus.app.core.billing.model

data class BillingProduct(
    val productId: String,
    val title: String,
    val description: String,
    val price: String,
    val isMostPopular: Boolean = false
)

data class PurchaseState(
    val isPremium: Boolean,
    val activeProductId: String? = null
)
