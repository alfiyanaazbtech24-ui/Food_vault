package com.example.food_vault.ui.recipe

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.food_vault.data.model.FoodItem
import com.example.food_vault.databinding.ActivityAddRecipeBinding
import com.example.food_vault.ui.viewmodel.FoodViewModel

class AddRecipeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddRecipeBinding
    private val viewModel: FoodViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddRecipe.setOnClickListener {

            val name = binding.etRecipeName.text.toString().trim()
            val steps = binding.etRecipeSteps.text.toString().trim()

            if (name.isEmpty() || steps.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val item = FoodItem(
                id = 0,
                name = name,
                description = "Custom recipe",
                price = 0.0,
                image = 0,
                isFavorite = false,
                steps = steps
            )

            viewModel.insertFood(item)

            Toast.makeText(this, "Recipe Added", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}