package com.example.food_vault.ui.payment

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.food_vault.databinding.ActivityPaymentBinding
import com.example.food_vault.ui.viewmodel.CartViewModel
import com.example.food_vault.utils.toast

class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding
    private val cartViewModel: CartViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnPayNow.setOnClickListener {
            processPayment()
        }
    }

    private fun processPayment() {
        // Simulated payment logic
        toast("Processing Payment...")

        // Clear cart after payment
        cartViewModel.clearCart()

        // Navigate to success screen
        val intent = Intent(this, PaymentSuccessActivity::class.java)
        startActivity(intent)
        finish()
    }
}