package com.example.ecommapp.ui.screens.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommapp.data.model.CartItem
import com.example.ecommapp.data.network.Product
import com.example.ecommapp.data.network.TokenDataStore
import com.example.ecommapp.data.repository.CartRepository
import com.example.ecommapp.data.repository.ProductRepository
import com.example.ecommapp.data.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductDetailUiState(isLoading = true))
    val uiState: StateFlow<ProductDetailUiState> = _uiState

    fun loadProduct(productId: Int) {
        viewModelScope.launch {
            val token = tokenDataStore.tokenFlow.first() ?: return@launch

            when (val result = productRepository.getProductsById(productId)) {
                is ResultWrapper.Success -> {
                    _uiState.value = ProductDetailUiState(product = result.data.first())
                }
                is ResultWrapper.Error -> {
                    _uiState.value = ProductDetailUiState(error = result.message)
                }
            }
        }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val existing = cartRepository.getItemById(product.id)

            val cartItem = existing?.copy(
                quantity = existing.quantity + 1
            ) ?: CartItem(
                id = product.id,
                name = product.name,
                price = product.price,
                quantity = 1,
                imageUrl = product.image_urls.firstOrNull() ?: ""
            )

            cartRepository.addOrUpdate(cartItem)
        }
    }
}
