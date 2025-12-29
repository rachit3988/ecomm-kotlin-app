package com.example.ecommapp.di

import com.example.ecommapp.data.local.dao.CartDao
import com.example.ecommapp.data.network.ApiService
import com.example.ecommapp.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideCategoryRepository(api: ApiService): CategoryRepository =
        CategoryRepositoryImpl(api)

    @Singleton
    @Provides
    fun provideProductRepository(api: ApiService): ProductRepository =
        ProductRepositoryImpl(api)

    @Singleton
    @Provides
    fun providesCartRepository(apiService: ApiService, dao: CartDao): CartRepository =
        CartRepositoryImpl(dao, apiService)
}
