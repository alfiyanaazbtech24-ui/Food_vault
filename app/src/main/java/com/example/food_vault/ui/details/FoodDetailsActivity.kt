package com.example.food_vault.ui.details

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.food_vault.data.model.CartItem
import com.example.food_vault.databinding.ActivityFoodDetailsBinding
import com.example.food_vault.ui.viewmodel.CartViewModel
import com.example.food_vault.utils.toast

class FoodDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFoodDetailsBinding
    private val cartViewModel: CartViewModel by viewModels()

    private var foodId = 0
    private var foodName = ""
    private var foodDesc = ""
    private var foodPrice = 0.0
    private var foodImage = 0
    private var foodSteps = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFoodDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        readIntent()
        bindUI()

        binding.btnAddToCart.setOnClickListener {
            addToCart()
        }
    }

    private fun readIntent() {
        intent.extras?.let { extras ->

            foodId = extras.getInt("food_id", 0)
            foodName = extras.getString("food_name", "")
            foodDesc = extras.getString("food_desc", "")
            foodImage = extras.getInt("food_img", 0)
            foodSteps = extras.getString("food_steps", "")

            // IMPORTANT SAFE READ
            foodPrice = when {
                extras.containsKey("food_price") -> extras.getDouble("food_price", 0.0)
                else -> 0.0
            }
        }
    }

    private fun bindUI() {
        binding.ivFood.setImageResource(foodImage)
        binding.tvName.text = foodName
        binding.tvDesc.text = foodDesc

        // FIX: formatted price
        binding.tvPrice.text = "₹%.2f".format(foodPrice)

        binding.tvSteps.text = foodSteps
    }

    private fun addToCart() {
        val item = CartItem(
            foodId = foodId,
            name = foodName,
            price = foodPrice,
            image = foodImage,
            quantity = 1
        )

        cartViewModel.insert(item)
        toast("Added to cart")

        android.util.Log.d("PRICE_DEBUG", "Received price = $foodPrice")
    }
}