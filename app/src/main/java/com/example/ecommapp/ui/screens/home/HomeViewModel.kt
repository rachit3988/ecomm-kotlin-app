package com.example.ecommapp.ui.screens.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommapp.data.network.TokenDataStore
import com.example.ecommapp.data.repository.CategoryRepository
import com.example.ecommapp.data.repository.ProductRepository
import com.example.ecommapp.data.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val categoryRepo: CategoryRepository,
    private val productRepo: ProductRepository,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    init {
        loadHomeScreen()
    }

    fun loadHomeScreen() {
        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            val token = tokenDataStore.tokenFlow.first()

            if (token.isNullOrEmpty()) {
                showError("User not logged in")
                return@launch
            }

            val bearer = "Bearer $token"

            val categories = when (val categoriesResult = categoryRepo.getCategories()) {
                is ResultWrapper.Success -> {
                    categoriesResult.data
                }

                is ResultWrapper.Error -> {
                    showError(categoriesResult.message)
                    return@launch
                }
            }

            val recentResult = productRepo.getRecentlyViewed(bearer)
            val recentlyViewed = when (recentResult) {
                is ResultWrapper.Success -> recentResult.data
                is ResultWrapper.Error -> {
                    showError(recentResult.message)
                    return@launch
                }
            }

            val popularResult = productRepo.getMostPopular()
            val mostPopular = when (popularResult) {
                is ResultWrapper.Success -> {
                    Log.d("TAG", "loadHomeScreen: Most popular " + popularResult.data)
                    popularResult.data
                }

                is ResultWrapper.Error -> {
                    showError(popularResult.message)
                    return@launch
                }
            }

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                categories = categories,
                recentlyViewed = recentlyViewed,
                mostPopular = mostPopular
            )

            Log.e(
                "HOME_VM",
                "FINAL STATE → loading=${_uiState.value.isLoading}, " +
                        "categories=${_uiState.value.categories.size}"
            )
        }
    }

    private fun showError(msg: String?) {
        _uiState.value = HomeUiState(
            isLoading = false,
            categories = emptyList(),
            recentlyViewed = emptyList(),
            mostPopular = emptyList(),
            error = msg ?: "Something went wrong"
        )
    }
}
