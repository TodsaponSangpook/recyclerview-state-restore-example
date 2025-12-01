package com.example.recyclerviewstateexample.ui.home

import android.os.Bundle
import android.os.Parcelable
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

    companion object {
        private const val KEY_LAYOUT_STATE = "key_layout_state"
    }

    private var shelvesRecyclerView: RecyclerView? = null
    private var shelvesLayoutManager: LinearLayoutManager? = null
    private var shelvesLayoutManagerState: Parcelable? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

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

        val restoredState = savedInstanceState?.getParcelable<Parcelable>(KEY_LAYOUT_STATE)
        val stateToRestore = shelvesLayoutManagerState ?: restoredState
        stateToRestore?.let { layoutManager.onRestoreInstanceState(it) }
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

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        val currentState = shelvesLayoutManager?.onSaveInstanceState() ?: shelvesLayoutManagerState
        currentState?.let { outState.putParcelable(KEY_LAYOUT_STATE, it) }
    }

    override fun onDestroyView() {
        shelvesLayoutManagerState = shelvesLayoutManager?.onSaveInstanceState()
        shelvesRecyclerView = null
        shelvesLayoutManager = null
        super.onDestroyView()
    }
}
