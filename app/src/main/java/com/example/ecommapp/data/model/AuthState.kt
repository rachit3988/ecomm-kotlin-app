package com.example.ecommapp.data.model

sealed class AuthState {
    object Authenticated : AuthState()
    object Unauthenticated : AuthState()
}
