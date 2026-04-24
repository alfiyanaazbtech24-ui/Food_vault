package com.example.food_vault.ui.cart

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.food_vault.data.model.CartItem
import com.example.food_vault.databinding.ActivityCartBinding
import com.example.food_vault.ui.payment.PaymentActivity
import com.example.food_vault.ui.viewmodel.CartViewModel
import java.util.Locale

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val cartViewModel: CartViewModel by viewModels()

    private lateinit var cartAdapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeCartItems()

        binding.btnCheckout.setOnClickListener {
            startActivity(Intent(this, PaymentActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            onIncrease = { item -> updateQuantity(item, +1) },
            onDecrease = { item -> updateQuantity(item, -1) },
            onDelete = { item -> cartViewModel.delete(item) }
        )

        binding.recyclerCart.apply {
            layoutManager = LinearLayoutManager(this@CartActivity)
            adapter = cartAdapter
            setHasFixedSize(true)
        }
    }

    private fun observeCartItems() {
        cartViewModel.cartItems.observe(this) { items ->
            cartAdapter.submitList(items)
            updateTotal(items)
        }
    }

    private fun updateQuantity(item: CartItem, delta: Int) {
        val newQuantity = item.quantity + delta

        if (newQuantity <= 0) {
            cartViewModel.delete(item)
        } else {
            cartViewModel.update(item.copy(quantity = newQuantity))
        }
    }

    private fun updateTotal(items: List<CartItem>) {
        val total = items.sumOf { it.price * it.quantity }

        binding.tvTotal.text = String.format(
            Locale.getDefault(),
            "Total: ₹%.2f",
            total
        )
    }
}