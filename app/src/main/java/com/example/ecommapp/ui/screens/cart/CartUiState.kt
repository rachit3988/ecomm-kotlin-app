package com.example.ecommapp.ui.screens.cart

import com.example.ecommapp.data.model.CartItem
import com.example.ecommapp.data.network.CheckoutResponse

data class CartUiState(
    val items: List<CartItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val checkoutSuccess: CheckoutResponse? = null
) {
    val totalAmount: Double
        get() = items.sumOf { it.price * it.quantity }
}
