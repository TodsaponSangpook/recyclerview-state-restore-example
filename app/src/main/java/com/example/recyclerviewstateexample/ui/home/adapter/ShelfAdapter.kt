package com.example.recyclerviewstateexample.ui.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewstateexample.R
import com.example.recyclerviewstateexample.model.ProductItem
import com.example.recyclerviewstateexample.model.Shelf

class ShelfAdapter(
    private val shelves: List<Shelf>,
    private val onProductClick: (ProductItem) -> Unit
) : RecyclerView.Adapter<ShelfAdapter.ShelfViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShelfViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shelf, parent, false)
        return ShelfViewHolder(view, onProductClick)
    }

    override fun onBindViewHolder(holder: ShelfViewHolder, position: Int) {
        holder.bind(shelves[position])
    }

    override fun getItemCount(): Int = shelves.size

    class ShelfViewHolder(
        itemView: View,
        private val onProductClick: (ProductItem) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val shelfTitle: TextView = itemView.findViewById(R.id.shelfTitleTextView)
        private val itemsRecycler: RecyclerView = itemView.findViewById(R.id.itemsRecyclerView)

        init {
            itemsRecycler.layoutManager =
                LinearLayoutManager(itemView.context, RecyclerView.HORIZONTAL, false)
            itemsRecycler.setHasFixedSize(true)
        }

        fun bind(shelf: Shelf) {
            shelfTitle.text = shelf.title
            itemsRecycler.adapter = ProductAdapter(shelf.items, onProductClick)
        }
    }
}
