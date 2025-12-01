package com.example.recyclerviewstateexample.ui.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewstateexample.databinding.ItemShelfBinding
import com.example.recyclerviewstateexample.model.ProductItem
import com.example.recyclerviewstateexample.model.Shelf

class ShelfAdapter(
    private val shelves: List<Shelf>,
    private val onProductClick: (ProductItem) -> Unit
) : RecyclerView.Adapter<ShelfAdapter.ShelfViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShelfViewHolder {
        val binding = ItemShelfBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ShelfViewHolder(binding, onProductClick)
    }

    override fun onBindViewHolder(holder: ShelfViewHolder, position: Int) {
        holder.bind(shelves[position])
    }

    override fun getItemCount(): Int = shelves.size

    class ShelfViewHolder(
        private val binding: ItemShelfBinding,
        private val onProductClick: (ProductItem) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.itemsRecyclerView.apply {
                layoutManager = LinearLayoutManager(
                    binding.root.context,
                    RecyclerView.HORIZONTAL,
                    false
                )
                setHasFixedSize(true)
            }
        }

        fun bind(shelf: Shelf) {
            binding.shelfTitleTextView.text = shelf.title
            binding.itemsRecyclerView.adapter = ProductAdapter(shelf.items, onProductClick)
        }
    }
}
