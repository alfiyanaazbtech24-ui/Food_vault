package com.example.food_vault.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.food_vault.data.database.FoodDatabase
import com.example.food_vault.data.model.FoodItem
import com.example.food_vault.data.repository.FoodRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FoodViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FoodRepository
    val allFood: LiveData<List<FoodItem>>
    val favoriteList: LiveData<List<FoodItem>>   // ✅ ADD THIS

    init {
        val dao = FoodDatabase.getDatabase(application).foodDao()
        repository = FoodRepository(dao)
        allFood = repository.allFood
        favoriteList = repository.favorites      // ✅ IMPORTANT
    }

    fun insertFood(item: FoodItem) {
        viewModelScope.launch {
            repository.insert(item)
        }
    }

    fun toggleFavorite(item: FoodItem) {
        val updated = item.copy(isFavorite = !item.isFavorite)

        viewModelScope.launch(Dispatchers.IO) {
            repository.update(updated)
        }
    }
}