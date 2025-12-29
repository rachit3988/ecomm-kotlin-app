package com.example.ecommapp.ui.screens.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommapp.data.network.TokenDataStore
import com.example.ecommapp.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository,
    private val tokenStore: TokenDataStore
) : ViewModel() {

    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()

    val token = tokenStore.tokenFlow

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage = _errorMessage.asStateFlow()

    private val _success = MutableStateFlow<Boolean?>(null)
    val success = _success.asStateFlow()

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loading.value = true
            _errorMessage.value = null
            _success.value = null

            val result = repository.login(email, password)

            _loading.value = false

            if (result.isSuccess) {
                val jwt = result.getOrNull()?.token ?: ""
                tokenStore.saveToken(jwt)
                _success.value = true
            } else {
                _errorMessage.value = result.exceptionOrNull()?.message ?: "Login failed"
            }
        }
    }

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _isSuccess = MutableStateFlow(false)
    val isSuccess = _isSuccess.asStateFlow()

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.register(name, email, password)

            _isLoading.value = false

            if (result.isSuccess) {
                _isSuccess.value = true
            } else {
                _error.value =
                    result.exceptionOrNull()?.message ?: "Registration failed"
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
            tokenStore.clearToken()
            _loading.value = false
            _errorMessage.value = null
            _success.value = true
        }
    }

    fun resetState() {
        _loading.value = false
        _errorMessage.value = null
        _success.value = null
    }
}