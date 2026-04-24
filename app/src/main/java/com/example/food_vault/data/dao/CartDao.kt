package com.example.food_vault.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.food_vault.data.model.CartItem

@Dao
interface CartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cartItem: CartItem)

    @Update
    suspend fun update(cartItem: CartItem)

    @Delete
    suspend fun delete(cartItem: CartItem)

    @Query("SELECT * FROM cart_table")
    fun getCartItems(): LiveData<List<CartItem>>

    @Query("DELETE FROM cart_table")
    suspend fun clearCart()
}