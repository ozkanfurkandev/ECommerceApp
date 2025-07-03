package com.example.trade.viewmodel

import android.app.Application
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.viewModelScope
import com.example.trade.model.CartItem
import com.example.trade.model.Product
import com.example.trade.repository.CartRepository
import com.example.trade.network.CartItemDto
import kotlinx.coroutines.launch
import com.example.trade.R
import android.util.Log

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val _cartItems = MutableLiveData<List<CartItem>>(emptyList())
    val cartItems: LiveData<List<CartItem>> get() = _cartItems
    private val repository = CartRepository()

    fun fetchCartFromServer(userId: String) {
        viewModelScope.launch {
            val response = repository.getCart(userId)
            if (response?.sepet != null) {
                _cartItems.value = response.sepet.mapNotNull { it.toCartItem() }
            } else {
                _cartItems.value = emptyList()
            }
        }
    }

    fun addToCartRemote(userId: String, product: Product, quantity: Int) {
        viewModelScope.launch {
            val response = repository.addToCart(userId, product.id.toString(), quantity.toString())
            Toast.makeText(getApplication(), response?.message ?: "Hata oluştu", Toast.LENGTH_SHORT).show()
        }
    }

    fun removeFromCartRemote(userId: String, product: Product) {
        viewModelScope.launch {
            val response = repository.removeFromCart(userId, product.id.toString())
            Toast.makeText(getApplication(), response?.message ?: "Hata oluştu", Toast.LENGTH_SHORT).show()
        }
    }

    fun addToCart(product: Product, quantity: Int) {
        val currentList = _cartItems.value?.toMutableList() ?: mutableListOf()
        val existingIndex = currentList.indexOfFirst { it.product.id == product.id }
        if (existingIndex >= 0) {
            val existing = currentList[existingIndex]
            val newQuantity = existing.quantity + quantity
            Log.d("CART_DEBUG", "Ürün zaten sepette. Eski adet: ${existing.quantity}, Eklenecek: $quantity, Yeni adet: $newQuantity")
            currentList[existingIndex] = existing.copy(quantity = newQuantity)
        } else {
            Log.d("CART_DEBUG", "Ürün sepete ilk kez ekleniyor. Adet: $quantity")
            currentList.add(CartItem(product, quantity))
        }
        _cartItems.value = currentList
    }

    fun increaseQuantity(product: Product) {
        val currentList = _cartItems.value?.toMutableList() ?: mutableListOf()
        val index = currentList.indexOfFirst { it.product.id == product.id }
        if (index >= 0) {
            val item = currentList[index]
            currentList[index] = item.copy(quantity = item.quantity + 1)
            _cartItems.value = currentList
        }
    }

    fun decreaseQuantity(product: Product) {
        val currentList = _cartItems.value?.toMutableList() ?: mutableListOf()
        val index = currentList.indexOfFirst { it.product.id == product.id }
        if (index >= 0) {
            val item = currentList[index]
            if (item.quantity > 1) {
                currentList[index] = item.copy(quantity = item.quantity - 1)
                _cartItems.value = currentList
            }
        }
    }

    fun getTotalPrice(): LiveData<Double> {
        val total = MediatorLiveData<Double>()
        total.addSource(_cartItems) { list ->
            total.value = list.sumOf { it.product.price * it.quantity }
        }
        return total
    }

    fun removeFromCart(product: Product) {
        val currentList = _cartItems.value?.toMutableList() ?: mutableListOf()
        val newList = currentList.filter { it.product.id != product.id }
        _cartItems.value = newList
    }
}

fun CartItemDto.toCartItem(): CartItem? {
    val id = urun_id?.toIntOrNull() ?: return null
    val name = urun_adi ?: return null
    val price = urun_fiyat?.toDoubleOrNull() ?: return null
    val imageUrl = if (!urun_resim.isNullOrEmpty()) "http://kasimadalan.pe.hu/urunler/resimler/$urun_resim" else null
    val quantity = urun_adet?.toIntOrNull() ?: 1
    return CartItem(
        product = Product(id, name, price, imageUrl, null, null),
        quantity = quantity
    )
} 