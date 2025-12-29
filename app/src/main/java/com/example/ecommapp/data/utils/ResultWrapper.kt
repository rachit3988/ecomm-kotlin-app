package com.example.ecommapp.data.utils

sealed class ResultWrapper<out T> {
    data class Success<T>(val data: T) : ResultWrapper<T>()
    data class Error(val message: String, val code: Int? = null) : ResultWrapper<Nothing>()
}