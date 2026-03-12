package com.aiplus.app.core.billing

import android.content.Context
import com.aiplus.app.core.billing.model.BillingProduct
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BillingManager(context: Context) {
    private val _products = MutableStateFlow<List<BillingProduct>>(emptyList())
    val products: StateFlow<List<BillingProduct>> = _products

    init {
        context.applicationContext
    }

    fun loadProducts() {
        _products.value = listOf(
            BillingProduct(BillingProducts.BASIC_MONTHLY, "Basic", "Great for casual use", "$9.99"),
            BillingProduct(BillingProducts.PRO_MONTHLY, "Pro", "Best value for creators", "$19.99", true),
            BillingProduct(BillingProducts.ULTRA_MONTHLY, "Ultra", "Unlimited premium performance", "$39.99")
        )
    }
}
