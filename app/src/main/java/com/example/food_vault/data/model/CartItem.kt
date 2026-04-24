package com.example.food_vault.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_table")
data class CartItem(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val foodId: Int,
    val name: String,
    val price: Double,
    val image: Int,
    val quantity: Int
)