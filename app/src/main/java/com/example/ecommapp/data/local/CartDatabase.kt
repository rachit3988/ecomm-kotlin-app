package com.example.ecommapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ecommapp.data.local.dao.CartDao
import com.example.ecommapp.data.local.entity.CartEntity

@Database(
    entities = [CartEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CartDatabase : RoomDatabase() {
    abstract fun cartDao(): CartDao
}
