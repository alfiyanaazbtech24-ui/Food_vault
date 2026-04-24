package com.example.food_vault.ui.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.food_vault.data.database.FoodDatabase
import com.example.food_vault.data.model.CartItem
import com.example.food_vault.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CartRepository
    val cartItems: LiveData<List<CartItem>>

    init {
        val dao = FoodDatabase.getDatabase(application).cartDao()
        repository = CartRepository(dao)
        cartItems = repository.cartItems
    }

    fun insert(item: CartItem) = viewModelScope.launch {
        repository.insert(item)
    }

    fun update(item: CartItem) = viewModelScope.launch {
        repository.update(item)
    }

    fun delete(item: CartItem) = viewModelScope.launch {
        repository.delete(item)
    }

    fun clearCart() = viewModelScope.launch {
        repository.clearCart()
    }
}