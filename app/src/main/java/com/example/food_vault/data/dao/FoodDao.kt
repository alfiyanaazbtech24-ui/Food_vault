package com.example.food_vault.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.food_vault.data.model.FoodItem

@Dao
interface FoodDao {

    @Query("SELECT * FROM food_table")
    fun getAllFood(): LiveData<List<FoodItem>>

    @Query("SELECT * FROM food_table")
    fun getAllFoodOnce(): List<FoodItem>

    @Query("SELECT * FROM food_table WHERE isFavorite = 1")
    fun getFavorites(): LiveData<List<FoodItem>>

    @Update
    suspend fun updateItem(item: FoodItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: FoodItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<FoodItem>)
}