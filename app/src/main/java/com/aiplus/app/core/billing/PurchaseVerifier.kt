package com.aiplus.app.core.billing

interface PurchaseVerifier {
    suspend fun verifyPurchaseToken(token: String, productId: String): Boolean
}

class PlaceholderPurchaseVerifier : PurchaseVerifier {
    override suspend fun verifyPurchaseToken(token: String, productId: String): Boolean {
        return token.isNotBlank() && productId.isNotBlank()
    }
}
