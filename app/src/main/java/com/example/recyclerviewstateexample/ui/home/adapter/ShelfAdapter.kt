package com.example.recyclerviewstateexample.ui.home.adapter

import android.os.Parcelable
import android.util.SparseArray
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

    private val scrollStates = SparseArray<Parcelable?>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShelfViewHolder {
        val binding = ItemShelfBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ShelfViewHolder(binding, onProductClick)
    }

    override fun onBindViewHolder(holder: ShelfViewHolder, position: Int) {
        holder.bind(
            shelf = shelves[position],
            scrollState = scrollStates[position]
        )
    }

    override fun getItemCount(): Int = shelves.size

    override fun onViewDetachedFromWindow(holder: ShelfViewHolder) {
        saveScrollState(holder)
        super.onViewDetachedFromWindow(holder)
    }

    override fun onViewRecycled(holder: ShelfViewHolder) {
        saveScrollState(holder)
        super.onViewRecycled(holder)
    }

    private fun saveScrollState(holder: ShelfViewHolder) {
        val position = holder.adapterPosition
        if (position == RecyclerView.NO_POSITION) return
        scrollStates.put(position, holder.getScrollState())
    }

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

        fun bind(shelf: Shelf, scrollState: Parcelable?) = with(binding) {
            shelfTitleTextView.text = shelf.title
            itemsRecyclerView.adapter = ProductAdapter(shelf.items, onProductClick)
            if (scrollState != null) {
                itemsRecyclerView.layoutManager?.onRestoreInstanceState(scrollState)
            } else {
                itemsRecyclerView.layoutManager?.scrollToPosition(0)
            }
        }

        fun getScrollState(): Parcelable? {
            return binding.itemsRecyclerView.layoutManager?.onSaveInstanceState()
        }
    }
}
