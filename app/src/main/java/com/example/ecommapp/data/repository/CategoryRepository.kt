package com.example.ecommapp.data.repository

import com.example.ecommapp.data.network.Category
import com.example.ecommapp.data.utils.ResultWrapper

interface CategoryRepository {
    suspend fun getCategories(): ResultWrapper<List<Category>>
}
