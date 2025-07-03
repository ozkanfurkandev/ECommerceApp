package com.example.trade.model

import com.example.trade.R

fun ProductDto.toProduct(): Product? {
    val id = id ?: return null
    val name = ad ?: return null
    val price = fiyat?.toDouble() ?: return null
    val imageUrl = if (!resim.isNullOrEmpty()) "http://kasimadalan.pe.hu/urunler/resimler/$resim" else null
    return Product(
        id = id,
        name = name,
        price = price,
        imageUrl = imageUrl,
        category = kategori,
        brand = marka
    )
} 