package com.example.ecommapp.ui.screens.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommapp.data.repository.ProductRepository
import com.example.ecommapp.data.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoryUiState(isLoading = true))
    val uiState: StateFlow<CategoryUiState> = _uiState

    fun loadProductsByCategory(categoryId: Int) {
        viewModelScope.launch {
            _uiState.value = CategoryUiState(isLoading = true)

            when (
                val result = productRepository.getProductsByCategory(
                    category = categoryId
                )
            ) {
                is ResultWrapper.Success -> {
                    _uiState.value = CategoryUiState(
                        products = result.data
                    )
                }

                is ResultWrapper.Error -> {
                    _uiState.value = CategoryUiState(
                        error = result.message
                    )
                }
            }
        }
    }
}