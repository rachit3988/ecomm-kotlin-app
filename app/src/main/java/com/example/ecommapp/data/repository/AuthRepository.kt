package com.example.ecommapp.data.repository

import com.example.ecommapp.data.model.AuthState
import com.example.ecommapp.data.network.ApiService
import com.example.ecommapp.data.network.LoginRequest
import com.example.ecommapp.data.network.LoginResponse
import com.example.ecommapp.data.network.RegisterRequest
import com.example.ecommapp.data.network.RegisterResponse
import com.example.ecommapp.data.network.TokenDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val tokenDataStore: TokenDataStore
) {
    val authState = MutableStateFlow<AuthState>(AuthState.Authenticated)

    suspend fun register(
        name: String,
        email: String,
        password: String
    ): Result<RegisterResponse> {
        return try {
            val response = apiService.register(
                RegisterRequest(name, email, password)
            )

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.token.isNotEmpty()) {
                    tokenDataStore.saveToken(body.token)

                    authState.value = AuthState.Authenticated

                    Result.success(body)
                } else {
                    Result.failure(Exception("Invalid register response"))
                }
            } else {
                Result.failure(Exception("Register failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(
        email: String,
        password: String
    ): Result<LoginResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.token.isNotEmpty()) {
                    tokenDataStore.saveToken(body.token) // ✅ ONLY THIS
                    authState.value = AuthState.Authenticated
                    Result.success(body)
                } else {
                    Result.failure(Exception("Invalid login response: token missing"))
                }
            } else {
                Result.failure(Exception("Login failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout() {
        tokenDataStore.clearToken()
        authState.value = AuthState.Unauthenticated
    }

}
