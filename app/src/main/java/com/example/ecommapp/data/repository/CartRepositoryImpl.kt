package com.example.ecommapp.data.repository

import com.example.ecommapp.data.local.dao.CartDao
import com.example.ecommapp.data.mapper.toCartItem
import com.example.ecommapp.data.mapper.toEntity
import com.example.ecommapp.data.model.CartItem
import com.example.ecommapp.data.network.ApiService
import com.example.ecommapp.data.network.CheckoutItemRequest
import com.example.ecommapp.data.network.CheckoutRequest
import com.example.ecommapp.data.network.CheckoutResponse
import com.example.ecommapp.data.utils.ResultWrapper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val dao: CartDao,
    private val apiService: ApiService
) : CartRepository {

    override fun observeCart(): Flow<List<CartItem>> =
        dao.observeCart().map { list -> list.map { it.toCartItem() } }

    override suspend fun addOrUpdate(item: CartItem) {
        dao.insertItem(item.toEntity())
    }

    override suspend fun remove(item: CartItem) {
        dao.deleteItem(item.toEntity())
    }

    override suspend fun clear() {
        dao.clearCart()
    }

    override suspend fun getItemById(id: Int): CartItem? {
        return dao.observeCart()
            .map { list -> list.find { it.id == id }?.toCartItem() }
            .first()
    }

    override suspend fun checkout(
        items: List<CartItem>
    ): ResultWrapper<CheckoutResponse> {
        return try {
            val request = CheckoutRequest(
                items = items.map {
                    CheckoutItemRequest(
                        product_id = it.id,
                        quantity = it.quantity
                    )
                }
            )

            val response = apiService.checkout(request)

            if (response.isSuccessful) {
                clear()
                ResultWrapper.Success(response.body()!!)
            } else {
                ResultWrapper.Error(
                    message = response.message(),
                    code = response.code()
                )
            }
        } catch (e: Exception) {
            ResultWrapper.Error(e.message ?: "Checkout failed")
        }
    }
}
