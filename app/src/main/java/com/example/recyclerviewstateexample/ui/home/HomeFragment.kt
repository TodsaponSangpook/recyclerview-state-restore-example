package com.example.recyclerviewstateexample.ui.home

import android.os.Bundle
import android.os.Parcelable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recyclerviewstateexample.R
import com.example.recyclerviewstateexample.data.ShelfRepository
import com.example.recyclerviewstateexample.databinding.FragmentHomeBinding
import com.example.recyclerviewstateexample.model.ProductItem
import com.example.recyclerviewstateexample.ui.detail.DetailFragment
import com.example.recyclerviewstateexample.ui.home.adapter.ShelfAdapter

class HomeFragment : Fragment() {

    companion object {
        private const val KEY_LAYOUT_STATE = "key_layout_state"
    }

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private var shelvesLayoutManager: LinearLayoutManager? = null
    private var shelvesLayoutManagerState: Parcelable? = null
    private val shelfAdapter by lazy {
        ShelfAdapter(
            shelves = ShelfRepository.getShelves(),
            onProductClick = ::navigateToDetail
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recyclerView = binding.shelvesRecyclerView

        val layoutManager = LinearLayoutManager(requireContext())
        shelvesLayoutManager = layoutManager

        recyclerView.layoutManager = layoutManager
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = shelfAdapter

        val restoredState = savedInstanceState?.getParcelable<Parcelable>(KEY_LAYOUT_STATE)
        val stateToRestore = shelvesLayoutManagerState ?: restoredState
        stateToRestore?.let { layoutManager.onRestoreInstanceState(it) }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        val currentState = shelvesLayoutManager?.onSaveInstanceState() ?: shelvesLayoutManagerState
        currentState?.let { outState.putParcelable(KEY_LAYOUT_STATE, it) }
    }

    override fun onDestroyView() {
        shelvesLayoutManagerState = shelvesLayoutManager?.onSaveInstanceState()
        binding.shelvesRecyclerView.adapter = null
        shelvesLayoutManager = null
        _binding = null
        super.onDestroyView()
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
