package com.example.trade.repository

import com.example.trade.network.AddToCartRequest
import com.example.trade.network.CartApiService
import com.example.trade.network.CartResponse
import com.example.trade.network.GetCartRequest
import com.example.trade.network.GetCartResponse
import com.example.trade.network.RemoveFromCartRequest
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class CartRepository {
    private val api: CartApiService by lazy {
        Retrofit.Builder()
            .baseUrl("http://kasimadalan.pe.hu/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CartApiService::class.java)
    }

    suspend fun addToCart(userId: String, productId: String, quantity: String): CartResponse? {
        val response = api.addToCart(AddToCartRequest(userId, productId, quantity))
        return response.body()
    }

    suspend fun removeFromCart(userId: String, productId: String): CartResponse? {
        val response = api.removeFromCart(RemoveFromCartRequest(userId, productId))
        return response.body()
    }

    suspend fun getCart(userId: String): GetCartResponse? {
        val response = api.getCart(GetCartRequest(userId))
        return response.body()
    }
} 