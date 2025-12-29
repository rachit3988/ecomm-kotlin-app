package com.example.ecommapp.data.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

data class RegisterRequest(
    val name: String,
    val email: String,
    val password: String
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String
)

data class Category(
    val id: Int,
    val name: String,
    val image_url: String
)

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val categoryId: Int,
    val price: Double,
    val stock: Int,
    val image_urls: List<String>,
    val rating: Double
)

data class RegisterResponse(
    val message: String,
    val user: User,
    val token: String
)

data class User(
    val id: Int,
    val name: String,
    val email: String
)


interface ApiService {

    @POST("register")
    suspend fun register(
        @Body req: RegisterRequest
    ): Response<RegisterResponse>

    // LOGIN → returns { "token": "..." }
    @POST("login")
    suspend fun login(
        @Body req: LoginRequest
    ): Response<LoginResponse>

    // ----- Protected endpoints -----

    @GET("categories")
    suspend fun getCategories(): Response<List<Category>>

    @GET("products")
    suspend fun getProducts(): Response<List<Product>>

    @GET("products")
    suspend fun getProductsByCategory(
        @Query("category") categoryId: Int
    ): Response<List<Product>>

    @GET("products")
    suspend fun getProductsById(
        @Query("id") id: Int
    ): Response<List<Product>>

    @GET("recently-viewed")
    suspend fun getRecentlyViewed(): Response<List<Product>>

    @GET("most-popular")
    suspend fun getMostPopular(): Response<List<Product>>

    @POST("checkout")
    suspend fun checkout(
        @Body request: CheckoutRequest
    ): Response<CheckoutResponse>
}

