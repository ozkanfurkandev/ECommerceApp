package com.example.trade.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.trade.model.Product
import com.example.trade.repository.HomeRepository
import kotlinx.coroutines.launch
import com.example.trade.R

class HomeViewModel : ViewModel() {
    private val repository = HomeRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        viewModelScope.launch {
            val result = repository.getProducts()
            Log.d("API_TEST", "Gelen ürünler: $result")
            _products.value = result
        }
    }
} 