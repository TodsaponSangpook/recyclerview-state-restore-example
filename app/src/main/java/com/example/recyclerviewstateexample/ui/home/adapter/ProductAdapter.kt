package com.example.recyclerviewstateexample.ui.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewstateexample.R
import com.example.recyclerviewstateexample.model.ProductItem

class ProductAdapter(
    private val products: List<ProductItem>,
    private val onProductClick: (ProductItem) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view, onProductClick)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount(): Int = products.size

    class ProductViewHolder(
        itemView: View,
        private val onProductClick: (ProductItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val name: TextView = itemView.findViewById(R.id.productNameTextView)
        private val price: TextView = itemView.findViewById(R.id.productPriceTextView)

        fun bind(item: ProductItem) {
            name.text = item.name
            price.text = item.formattedPrice
            itemView.setOnClickListener { onProductClick(item) }
        }
    }
}
