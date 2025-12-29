package com.example.ecommapp.ui.screens.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommapp.data.model.CartItem
import com.example.ecommapp.data.network.CheckoutResponse
import com.example.ecommapp.data.repository.CartRepository
import com.example.ecommapp.data.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val repository: CartRepository
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    private val _error = MutableStateFlow<String?>(null)
    private val _checkoutSuccess = MutableStateFlow<CheckoutResponse?>(null)

    val uiState: StateFlow<CartUiState> =
        repository.observeCart()
            .map {
                CartUiState(
                    items = it,
                    isLoading = _loading.value,
                    error = _error.value,
                    checkoutSuccess = _checkoutSuccess.value
                )
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                CartUiState(isLoading = true)
            )

    fun checkout() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null

            val result = repository.checkout(uiState.value.items)

            _loading.value = false

            when (result) {
                is ResultWrapper.Success -> {
                    _checkoutSuccess.value = result.data
                }
                is ResultWrapper.Error -> {
                    _error.value = result.message
                }
            }
        }
    }

    fun clearCheckoutState() {
        _checkoutSuccess.value = null
    }

    fun increaseQuantity(itemId: Int) = update(itemId) {
        it.copy(quantity = it.quantity + 1)
    }

    fun decreaseQuantity(itemId: Int) = update(itemId) {
        if (it.quantity > 1) it.copy(quantity = it.quantity - 1) else it
    }

    fun removeItem(itemId: Int) = viewModelScope.launch {
        uiState.value.items.find { it.id == itemId }?.let {
            repository.remove(it)
        }
    }

    private fun update(id: Int, transform: (CartItem) -> CartItem) {
        viewModelScope.launch {
            uiState.value.items.find { it.id == id }?.let {
                repository.addOrUpdate(transform(it))
            }
        }
    }
}

