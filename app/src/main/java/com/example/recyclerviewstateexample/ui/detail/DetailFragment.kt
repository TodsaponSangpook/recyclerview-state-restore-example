package com.example.recyclerviewstateexample.ui.detail

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.example.recyclerviewstateexample.R
import com.example.recyclerviewstateexample.model.ProductItem

class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val product = requireArguments().getParcelable<ProductItem>(ARG_PRODUCT)
        bindProductDetails(view, product)
    }

    private fun bindProductDetails(view: View, product: ProductItem?) {
        val nameTextView: TextView = view.findViewById(R.id.detailProductNameTextView)
        val priceTextView: TextView = view.findViewById(R.id.detailProductPriceTextView)
        val descriptionTextView: TextView = view.findViewById(R.id.detailProductDescriptionTextView)

        nameTextView.text = product?.name ?: getString(R.string.detail_placeholder_name)
        priceTextView.text = product?.formattedPrice ?: getString(R.string.detail_placeholder_price)
        descriptionTextView.text =
            product?.description ?: getString(R.string.detail_placeholder_description)
    }

    companion object {
        const val TAG = "DetailFragment"
        private const val ARG_PRODUCT = "arg_product"

        fun newInstance(product: ProductItem): DetailFragment {
            return DetailFragment().apply {
                arguments = bundleOf(ARG_PRODUCT to product)
            }
        }
    }
}
