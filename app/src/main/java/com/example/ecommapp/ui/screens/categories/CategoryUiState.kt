package com.example.ecommapp.ui.screens.categories

import com.example.ecommapp.data.network.Product

data class CategoryUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)
