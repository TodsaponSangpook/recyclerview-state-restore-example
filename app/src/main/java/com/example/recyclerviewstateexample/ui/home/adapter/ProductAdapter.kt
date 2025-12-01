package com.example.recyclerviewstateexample.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewstateexample.databinding.ItemProductBinding
import com.example.recyclerviewstateexample.model.ProductItem

class ProductAdapter(
    private val products: List<ProductItem>,
    private val onProductClick: (ProductItem) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding, onProductClick)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount(): Int = products.size

    class ProductViewHolder(
        private val binding: ItemProductBinding,
        private val onProductClick: (ProductItem) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ProductItem) {
            binding.productNameTextView.text = item.name
            binding.productPriceTextView.text = item.formattedPrice
            binding.root.setOnClickListener { onProductClick(item) }
        }
    }
}
