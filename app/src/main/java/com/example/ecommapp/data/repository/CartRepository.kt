package com.example.ecommapp.data.repository

import com.example.ecommapp.data.model.CartItem
import com.example.ecommapp.data.network.CheckoutResponse
import com.example.ecommapp.data.utils.ResultWrapper
import kotlinx.coroutines.flow.Flow

interface CartRepository {
    fun observeCart(): Flow<List<CartItem>>
    suspend fun addOrUpdate(item: CartItem)
    suspend fun remove(item: CartItem)
    suspend fun clear()
    suspend fun getItemById(id: Int): CartItem?
    suspend fun checkout(items: List<CartItem>): ResultWrapper<CheckoutResponse>
}
