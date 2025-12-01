package com.example.recyclerviewstateexample.data

import com.example.recyclerviewstateexample.model.ProductItem
import com.example.recyclerviewstateexample.model.Shelf
import java.util.UUID

object ShelfRepository {

    fun getShelves(): List<Shelf> {
        val electronics = Shelf(
            title = "Gadgets",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Smartphone X",
                    description = "6.5\" display, 256 GB storage, 48 MP camera.",
                    price = 29900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Wireless Earbuds",
                    description = "Active noise cancelling with 30-hour battery.",
                    price = 5200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Smartwatch Air",
                    description = "Always-on display with fitness tracking.",
                    price = 8900.0
                )
            )
        )

        val homeOffice = Shelf(
            title = "Home Office",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Ergo Chair",
                    description = "Mesh back support with adjustable lumbar.",
                    price = 14500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Standing Desk",
                    description = "Electric height adjustment from 70-120 cm.",
                    price = 19900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Desk Lamp",
                    description = "USB-C powered lamp with three color modes.",
                    price = 1900.0
                )
            )
        )

        val lifestyle = Shelf(
            title = "Lifestyle",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Yoga Mat Pro",
                    description = "Non-slip surface with 6 mm cushioning.",
                    price = 1290.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Insulated Bottle",
                    description = "Keeps drinks cold for 24 hours or hot for 12.",
                    price = 890.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Travel Backpack",
                    description = "20L everyday backpack with laptop sleeve.",
                    price = 3200.0
                )
            )
        )

        return listOf(electronics, homeOffice, lifestyle)
    }
}
