package com.example.trade.repository

import com.example.trade.model.Product
import com.example.trade.model.ProductDto
import com.example.trade.model.toProduct
import com.example.trade.network.ProductApiService
import com.example.trade.network.ProductListResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class HomeRepository {
    private val api: ProductApiService by lazy {
        Retrofit.Builder()
            .baseUrl("http://kasimadalan.pe.hu/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductApiService::class.java)
    }

    suspend fun getProducts(): List<Product> {
        val response = api.getProducts()
        if (response.isSuccessful) {
            return response.body()?.urunler?.mapNotNull { it?.toProduct() } ?: emptyList()
        }
        return emptyList()
    }
} 