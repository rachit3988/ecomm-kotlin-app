package com.example.ecommapp.ui.screens.product

import com.example.ecommapp.data.network.Product

data class ProductDetailUiState(
    val isLoading: Boolean = false,
    val product: Product? = null,
    val error: String? = null
)
