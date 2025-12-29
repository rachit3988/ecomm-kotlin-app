package com.example.ecommapp.di

import android.content.Context
import androidx.room.Room
import com.example.ecommapp.data.local.CartDatabase
import com.example.ecommapp.data.local.dao.CartDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideCartDatabase(
        @ApplicationContext context: Context
    ): CartDatabase =
        Room.databaseBuilder(
            context,
            CartDatabase::class.java,
            "cart_db"
        ).build()

    @Provides
    fun provideCartDao(db: CartDatabase): CartDao = db.cartDao()
}
