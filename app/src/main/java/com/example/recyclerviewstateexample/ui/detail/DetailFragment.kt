package com.example.recyclerviewstateexample.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.recyclerviewstateexample.R
import com.example.recyclerviewstateexample.databinding.FragmentDetailBinding
import com.example.recyclerviewstateexample.model.ProductItem

class DetailFragment : Fragment() {

    companion object {
        const val TAG = "DetailFragment"
        private const val ARG_PRODUCT = "arg_product"

        fun newInstance(product: ProductItem): DetailFragment {
            return DetailFragment().apply {
                arguments = bundleOf(ARG_PRODUCT to product)
            }
        }
    }

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val product = requireArguments().getParcelable<ProductItem>(ARG_PRODUCT)
        bindProductDetails(product)
    }

    private fun bindProductDetails(product: ProductItem?) = with(binding) {
        detailProductNameTextView.text =
            product?.name ?: getString(R.string.detail_placeholder_name)
        detailProductPriceTextView.text =
            product?.formattedPrice ?: getString(R.string.detail_placeholder_price)
        detailProductDescriptionTextView.text =
            product?.description ?: getString(R.string.detail_placeholder_description)
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
