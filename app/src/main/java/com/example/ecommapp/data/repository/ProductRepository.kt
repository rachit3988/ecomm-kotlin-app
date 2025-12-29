package com.example.ecommapp.data.repository

import com.example.ecommapp.data.network.Product
import com.example.ecommapp.data.utils.ResultWrapper

interface ProductRepository {
    suspend fun getAllProducts(): ResultWrapper<List<Product>>
    suspend fun getRecentlyViewed(token: String): ResultWrapper<List<Product>>
    suspend fun getMostPopular(): ResultWrapper<List<Product>>
    suspend fun getProductsByCategory(category: Int): ResultWrapper<List<Product>>
    suspend fun getProductsById(id: Int): ResultWrapper<List<Product>>
}