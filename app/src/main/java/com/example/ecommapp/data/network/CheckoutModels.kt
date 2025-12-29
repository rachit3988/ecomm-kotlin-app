package com.example.ecommapp.data.network

data class CheckoutItemRequest(
    val product_id: Int,
    val quantity: Int
)

data class CheckoutRequest(
    val items: List<CheckoutItemRequest>
)

data class CheckoutItemResponse(
    val product_id: Int,
    val quantity: Int,
    val price: Double
)

data class CheckoutResponse(
    val order_id: Long,
    val total_amount: Double,
    val items: List<CheckoutItemResponse>
)
