package com.example.ecommapp.ui.screens.home

import com.example.ecommapp.data.network.Category
import com.example.ecommapp.data.network.Product

data class HomeUiState(
    val isLoading: Boolean = false,
    val categories: List<Category> = emptyList(),
    val recentlyViewed: List<Product> = emptyList(),
    val mostPopular: List<Product> = emptyList(),
    val error: String? = null
)