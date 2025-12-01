package com.example.recyclerviewstateexample.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ProductItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Double
) : Parcelable {
    val formattedPrice: String
        get() = "THB %.2f".format(price)
}
