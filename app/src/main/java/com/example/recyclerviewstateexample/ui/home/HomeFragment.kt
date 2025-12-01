package com.example.recyclerviewstateexample.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerviewstateexample.R
import com.example.recyclerviewstateexample.data.ShelfRepository
import com.example.recyclerviewstateexample.model.ProductItem
import com.example.recyclerviewstateexample.ui.detail.DetailFragment
import com.example.recyclerviewstateexample.ui.home.adapter.ShelfAdapter

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val shelvesRecyclerView: RecyclerView = view.findViewById(R.id.shelvesRecyclerView)
        shelvesRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        shelvesRecyclerView.setHasFixedSize(true)
        shelvesRecyclerView.adapter = ShelfAdapter(
            shelves = ShelfRepository.getShelves(),
            onProductClick = ::navigateToDetail
        )
    }

    private fun navigateToDetail(product: ProductItem) {
        parentFragmentManager.commit {
            replace(
                R.id.fragment_container_view,
                DetailFragment.newInstance(product)
            )
            addToBackStack(DetailFragment.TAG)
        }
    }
}
