package com.example.food_vault.ui.favorite

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.food_vault.databinding.ActivityFavoriteBinding
import com.example.food_vault.ui.home.HomeAdapter
import com.example.food_vault.ui.viewmodel.FoodViewModel

class FavoriteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoriteBinding
    private val viewModel: FoodViewModel by viewModels()
    private lateinit var adapter: HomeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFavoriteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()

        // Observe only allFood
        viewModel.favoriteList.observe(this) { list ->
            adapter.submitList(list)
        }
    }

    private fun setupRecycler() {
        adapter = HomeAdapter(
            onClick = {},
            onFavoriteClick = { item ->
                viewModel.toggleFavorite(item)   // call ViewModel function
            }
        )
        binding.recyclerFavorites.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerFavorites.adapter = adapter
    }
}