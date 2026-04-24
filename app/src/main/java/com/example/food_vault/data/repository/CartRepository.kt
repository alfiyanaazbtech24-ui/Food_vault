package com.example.food_vault.data.repository

import androidx.lifecycle.LiveData
import com.example.food_vault.data.dao.CartDao
import com.example.food_vault.data.model.CartItem

class CartRepository(private val cartDao: CartDao) {

    val cartItems: LiveData<List<CartItem>> = cartDao.getCartItems()

    suspend fun insert(item: CartItem) = cartDao.insert(item)
    suspend fun update(item: CartItem) = cartDao.update(item)
    suspend fun delete(item: CartItem) = cartDao.delete(item)
    suspend fun clearCart() = cartDao.clearCart()
}