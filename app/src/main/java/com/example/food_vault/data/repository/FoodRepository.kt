package com.example.food_vault.data.repository

import androidx.lifecycle.LiveData
import com.example.food_vault.data.dao.FoodDao
import com.example.food_vault.data.model.FoodItem

class FoodRepository(private val foodDao: FoodDao) {

    val allFood: LiveData<List<FoodItem>> = foodDao.getAllFood()

    // LIVE favorites
    val favorites: LiveData<List<FoodItem>> = foodDao.getFavorites()

    suspend fun insert(item: FoodItem) {
        foodDao.insert(item)
    }

    suspend fun update(item: FoodItem) {
        foodDao.updateItem(item)
    }
}

