package com.example.food_vault.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.GridLayoutManager
import com.example.food_vault.data.model.FoodItem
import com.example.food_vault.databinding.ActivityHomeBinding
import com.example.food_vault.ui.auth.LoginActivity
import com.example.food_vault.ui.cart.CartActivity
import com.example.food_vault.ui.details.FoodDetailsActivity
import com.example.food_vault.ui.favorite.FavoriteActivity
import com.example.food_vault.ui.recipe.AddRecipeActivity
import com.example.food_vault.ui.viewmodel.FoodViewModel
import com.example.food_vault.utils.PreferencesManager

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: FoodViewModel by viewModels()
    private lateinit var adapter: HomeAdapter

    private var fullList = listOf<FoodItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = PreferencesManager(this)
        if (!prefs.isLoggedIn()) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        observeData()
        setupSearch()
        setupButtons()
    }

    private fun setupRecycler() {

        adapter = HomeAdapter(
            onClick = { item ->
                val intent = Intent(this, FoodDetailsActivity::class.java)
                intent.putExtra("food_id", item.id)
                intent.putExtra("food_name", item.name)
                intent.putExtra("food_desc", item.description)
                intent.putExtra("food_price", item.price)
                intent.putExtra("food_img", item.image)
                intent.putExtra("food_steps", item.steps)
                startActivity(intent)
            },
            onFavoriteClick = { item ->
                viewModel.toggleFavorite(item)
            }
        )

        binding.recyclerFood.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerFood.adapter = adapter
    }

    private fun setupButtons() {

        binding.btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        binding.btnFavorites.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }

        binding.btnAddRecipe.setOnClickListener {
            startActivity(Intent(this, AddRecipeActivity::class.java))
        }
    }

    private fun observeData() {
        viewModel.allFood.observe(this) { list ->

            android.util.Log.d("FOOD_DEBUG", "Size: ${list?.size}")

            fullList = list ?: emptyList()
            adapter.submitList(fullList)
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener { text ->
            val query = text?.toString()?.lowercase()?.trim() ?: ""

            val filtered = fullList.filter {
                it.name.lowercase().contains(query)
            }

            adapter.submitList(filtered)
        }
    }
}