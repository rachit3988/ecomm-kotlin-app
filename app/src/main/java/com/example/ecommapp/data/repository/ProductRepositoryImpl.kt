package com.example.ecommapp.data.repository

import com.example.ecommapp.data.network.ApiService
import com.example.ecommapp.data.network.Product
import com.example.ecommapp.data.utils.ResultWrapper
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : ProductRepository {

    override suspend fun getAllProducts(): ResultWrapper<List<Product>> {
        return safeCall { apiService.getProducts() }
    }

    override suspend fun getRecentlyViewed(token: String): ResultWrapper<List<Product>> {
        return safeCall { apiService.getRecentlyViewed() }
    }

    override suspend fun getMostPopular(): ResultWrapper<List<Product>> {
        return safeCall { apiService.getMostPopular() }
    }

    override suspend fun getProductsByCategory(category: Int): ResultWrapper<List<Product>> {
        return safeCall { apiService.getProductsByCategory(category) }
    }

    override suspend fun getProductsById(id: Int): ResultWrapper<List<Product>> {
        return safeCall { apiService.getProductsById(id) }
    }

    private inline fun safeCall(apiCall: () -> retrofit2.Response<List<Product>>): ResultWrapper<List<Product>> {
        return try {
            val response = apiCall()
            if (response.isSuccessful) {
                ResultWrapper.Success(response.body() ?: emptyList())
            } else {
                ResultWrapper.Error(
                    message = response.message(),
                    code = response.code()
                )
            }
        } catch (e: Exception) {
            ResultWrapper.Error(e.message ?: "Unknown error")
        }
    }
}
