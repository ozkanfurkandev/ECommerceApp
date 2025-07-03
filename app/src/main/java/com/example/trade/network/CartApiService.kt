package com.example.trade.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

// Sepete ürün ekleme isteği
data class AddToCartRequest(
    val userId: String,
    val productId: String,
    val quantity: String
)

data class CartResponse(
    val success: Int,
    val message: String
)

data class RemoveFromCartRequest(
    val userId: String,
    val productId: String
)

data class GetCartRequest(
    val userId: String
)

data class GetCartResponse(
    val sepet: List<CartItemDto>?
)

data class CartItemDto(
    val sepet_id: String?,
    val urun_id: String?,
    val urun_adi: String?,
    val urun_resim: String?,
    val urun_fiyat: String?,
    val urun_adet: String?
)

interface CartApiService {
    @POST("urunler/sepeteUrunEkle.php")
    suspend fun addToCart(@Body request: AddToCartRequest): Response<CartResponse>

    @POST("urunler/sepettenUrunSil.php")
    suspend fun removeFromCart(@Body request: RemoveFromCartRequest): Response<CartResponse>

    @POST("urunler/sepetGetir.php")
    suspend fun getCart(@Body request: GetCartRequest): Response<GetCartResponse>
} 