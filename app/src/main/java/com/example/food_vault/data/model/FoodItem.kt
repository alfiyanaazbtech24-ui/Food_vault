package com.example.food_vault.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_table")
data class FoodItem(

    @PrimaryKey(autoGenerate = false)
    val id: Int,

    val name: String,
    val description: String,
    val price: Double,
    val image: Int,
    var isFavorite: Boolean = false,
    val steps: String
)