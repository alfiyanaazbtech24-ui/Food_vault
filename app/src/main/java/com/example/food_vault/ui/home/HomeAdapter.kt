package com.example.food_vault.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.food_vault.data.model.FoodItem
import com.example.food_vault.databinding.ItemFoodBinding

class HomeAdapter(
    private val onClick: (FoodItem) -> Unit,
    private val onFavoriteClick: (FoodItem) -> Unit
) : ListAdapter<FoodItem, HomeAdapter.FoodViewHolder>(DiffCallback()) {

    inner class FoodViewHolder(
        private val binding: ItemFoodBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FoodItem) {

            binding.tvName.text = item.name
            binding.ivFood.setImageResource(item.image)

            // favorite UI state (optional icon logic)
            binding.btnFav.text = if (item.isFavorite) "♥" else "♡"

            // open details
            binding.root.setOnClickListener {
                onClick(item)
            }

            // favorite click
            binding.btnFav.setOnClickListener {
                onFavoriteClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<FoodItem>() {

        override fun areItemsTheSame(oldItem: FoodItem, newItem: FoodItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FoodItem, newItem: FoodItem): Boolean {
            return oldItem == newItem
        }
    }
}