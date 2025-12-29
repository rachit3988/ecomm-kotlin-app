package com.example.ecommapp.data.repository

import android.util.Log
import com.example.ecommapp.data.network.ApiService
import com.example.ecommapp.data.network.Category
import com.example.ecommapp.data.utils.ResultWrapper
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : CategoryRepository {

    override suspend fun getCategories(): ResultWrapper<List<Category>> {
        return try {
            val response = apiService.getCategories()

            if (response.isSuccessful) {
                Log.d("TAG", "getCategories: " + response.body())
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
