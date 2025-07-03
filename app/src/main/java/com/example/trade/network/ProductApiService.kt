package com.example.trade.network

import com.example.trade.model.ProductDto
import retrofit2.Response
import retrofit2.http.GET

data class ProductListResponse(
    val urunler: List<ProductDto>?
)

interface ProductApiService {
    @GET("urunler/tumUrunleriGetir.php")
    suspend fun getProducts(): Response<ProductListResponse>
} 