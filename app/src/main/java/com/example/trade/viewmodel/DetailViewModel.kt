package com.example.trade.viewmodel

import androidx.lifecycle.ViewModel
import com.example.trade.repository.DetailRepository

class DetailViewModel : ViewModel() {
    private val repository = DetailRepository()
    // LiveData ve veri akışı burada olacak
} 