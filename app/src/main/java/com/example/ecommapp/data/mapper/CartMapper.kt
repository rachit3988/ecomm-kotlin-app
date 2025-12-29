package com.example.ecommapp.data.mapper

import com.example.ecommapp.data.local.entity.CartEntity
import com.example.ecommapp.data.model.CartItem

fun CartEntity.toCartItem(): CartItem {
    return CartItem(
        id = id,
        name = name,
        price = price,
        quantity = quantity,
        imageUrl = imageUrl
    )
}

fun CartItem.toEntity(): CartEntity {
    return CartEntity(
        id = id,
        name = name,
        price = price,
        quantity = quantity,
        imageUrl = imageUrl
    )
}
