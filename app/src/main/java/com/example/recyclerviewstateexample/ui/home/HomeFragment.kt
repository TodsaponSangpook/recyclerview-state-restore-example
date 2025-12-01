package com.example.recyclerviewstateexample.ui.home

import android.os.Bundle
import android.os.Parcelable
import android.view.View
import androidx.core.os.BundleCompat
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

    private var shelvesRecyclerView: RecyclerView? = null
    private var shelvesLayoutManager: LinearLayoutManager? = null
    private var layoutManagerState: Parcelable? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        layoutManagerState = layoutManagerState
            ?: savedInstanceState?.let {
                BundleCompat.getParcelable(
                    it,
                    KEY_LAYOUT_MANAGER_STATE,
                    Parcelable::class.java
                )
            }

        val recyclerView: RecyclerView = view.findViewById(R.id.shelvesRecyclerView)
        shelvesRecyclerView = recyclerView

        val layoutManager = LinearLayoutManager(requireContext())
        shelvesLayoutManager = layoutManager

        recyclerView.layoutManager = layoutManager
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = ShelfAdapter(
            shelves = ShelfRepository.getShelves(),
            onProductClick = ::navigateToDetail
        )

        restoreLayoutManagerState()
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

    override fun onDestroyView() {
        layoutManagerState = shelvesLayoutManager?.onSaveInstanceState()
        shelvesRecyclerView = null
        shelvesLayoutManager = null
        super.onDestroyView()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        layoutManagerState = layoutManagerState ?: shelvesLayoutManager?.onSaveInstanceState()
        layoutManagerState?.let {
            outState.putParcelable(KEY_LAYOUT_MANAGER_STATE, it)
        }
    }

    private fun restoreLayoutManagerState() {
        val managerState = layoutManagerState ?: return
        shelvesLayoutManager?.onRestoreInstanceState(managerState)
        layoutManagerState = null
    }

    companion object {
        private const val KEY_LAYOUT_MANAGER_STATE = "home_layout_manager_state"
    }
}
