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
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Tablet Plus",
                    description = "11\" display, stylus support, 512 GB storage.",
                    price = 35900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Portable Speaker",
                    description = "360° sound with 18-hour battery life.",
                    price = 4200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Fitness Tracker Pro",
                    description = "Heart-rate, SpO2, and sleep tracking.",
                    price = 3400.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Laptop Air 14",
                    description = "14\" ultrabook with 16 GB RAM, 1 TB SSD.",
                    price = 45900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Action Camera 4K",
                    description = "Waterproof up to 20 m, shoots 4K60 video.",
                    price = 12900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Smart Home Hub",
                    description = "Controls lights, thermostat, and locks.",
                    price = 5900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Noise Cancel Headphones",
                    description = "Over-ear design with adaptive ANC.",
                    price = 12900.0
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
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "UltraWide Monitor",
                    description = "27\" QHD IPS panel with USB-C.",
                    price = 16900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Mechanical Keyboard",
                    description = "Hot-swappable switches with RGB lighting.",
                    price = 4500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Ergonomic Mouse",
                    description = "Vertical grip design that reduces strain.",
                    price = 2300.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Desk Organizer Set",
                    description = "Cable tray, pen holder, and file stand.",
                    price = 1500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "4K Webcam",
                    description = "Auto-focus lens with low-light correction.",
                    price = 3900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "USB-C Dock",
                    description = "9-in-1 dock with HDMI and Ethernet.",
                    price = 3200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Noise Cancel Headset",
                    description = "Dual-mic boom for crystal clear calls.",
                    price = 6500.0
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
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Running Shoes Max",
                    description = "Responsive cushioning for daily training.",
                    price = 4200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Smart Scale Mini",
                    description = "Body composition with Wi-Fi sync.",
                    price = 2500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Aromatherapy Diffuser",
                    description = "400 ml tank with auto shutoff timer.",
                    price = 1300.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Portable Blender Go",
                    description = "USB rechargeable six-blade mixer.",
                    price = 1500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Fitness Band Flex",
                    description = "Swim-proof tracker with GPS tethering.",
                    price = 2800.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Weekender Duffle",
                    description = "35L carry-on friendly travel bag.",
                    price = 2900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Polarized Sunglasses",
                    description = "UV400 lenses with protective case.",
                    price = 1800.0
                )
            )
        )

        val kitchenEssentials = Shelf(
            title = "Kitchen Essentials",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Chef Knife Set",
                    description = "8-piece stainless steel knives with block.",
                    price = 3900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Nonstick Pan 28cm",
                    description = "Triple-layer coating for even heating.",
                    price = 2100.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Bamboo Cutting Board",
                    description = "Large reversible prep surface.",
                    price = 950.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "High-Power Blender",
                    description = "1200W motor with durable glass jar.",
                    price = 5600.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Compact Food Processor",
                    description = "7-cup bowl with multiple blades.",
                    price = 4800.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Electric Kettle Glass",
                    description = "1.7L fast-boil kettle with auto shutoff.",
                    price = 1500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Cast Iron Dutch Oven",
                    description = "5L oven-safe pot up to 240°C.",
                    price = 4900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Silicone Spatula Set",
                    description = "Heat resistant tools up to 260°C.",
                    price = 690.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Digital Air Fryer",
                    description = "5L basket with programmable presets.",
                    price = 3900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Stainless Mixing Bowls",
                    description = "5-piece nesting set with lids.",
                    price = 1700.0
                )
            )
        )

        val outdoorGear = Shelf(
            title = "Outdoor Gear",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Trail Hiking Boots",
                    description = "Waterproof leather with ankle support.",
                    price = 3600.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Lightweight Camping Tent",
                    description = "3-person shelter complete with rainfly.",
                    price = 5200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Insulated Sleeping Bag",
                    description = "Comfort rated to -5°C for all seasons.",
                    price = 2800.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Portable Gas Stove",
                    description = "Dual burners with electric ignition.",
                    price = 3100.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Carbon Trekking Poles",
                    description = "Adjustable poles with cork grips.",
                    price = 2100.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Hydration Daypack",
                    description = "18L pack with 2L reservoir included.",
                    price = 2900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Rechargeable LED Lantern",
                    description = "1000-lumen lantern with USB output.",
                    price = 1600.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Folding Camp Chair",
                    description = "Compact chair with cup holder pocket.",
                    price = 1400.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Travel Hammock",
                    description = "Ripstop fabric hammock with straps.",
                    price = 1200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Stormproof Jacket",
                    description = "Seam-sealed shell with adjustable hood.",
                    price = 4500.0
                )
            )
        )

        val beautyCare = Shelf(
            title = "Beauty & Care",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Gentle Facial Cleanser",
                    description = "Sulfate-free cleanser with ceramides.",
                    price = 790.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Hydrating Moisturizer",
                    description = "Lightweight cream with hyaluronic acid.",
                    price = 990.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Vitamin C Serum",
                    description = "15% stabilized vitamin C blend.",
                    price = 1290.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Ionic Hair Dryer",
                    description = "2000W dryer with diffuser attachment.",
                    price = 2300.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Ceramic Hair Straightener",
                    description = "Floating plates with temperature control.",
                    price = 2100.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Precision Beard Trimmer",
                    description = "USB rechargeable with 10 guards.",
                    price = 1500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Deluxe Nail Care Kit",
                    description = "Stainless tools packed in travel case.",
                    price = 850.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Shea Body Lotion",
                    description = "48-hour hydration with shea butter.",
                    price = 690.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "SPF50 Daily Sunscreen",
                    description = "Oil-free UVA/UVB protection.",
                    price = 890.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Signature Eau de Parfum",
                    description = "Warm floral scent in 50 ml bottle.",
                    price = 2700.0
                )
            )
        )

        val booksStationery = Shelf(
            title = "Books & Stationery",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Hardcover Weekly Planner",
                    description = "Undated planner with habit tracker.",
                    price = 650.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Premium Gel Pen Set",
                    description = "12 colors filled with quick-dry ink.",
                    price = 420.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Recycled Notebook Pack",
                    description = "3-pack dotted A5 notebooks.",
                    price = 380.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Minimal Desk Calendar",
                    description = "Acrylic stand with monthly cards.",
                    price = 450.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Magnetic Bookmark Set",
                    description = "Six slim magnetic bookmarks.",
                    price = 250.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Desk Organizer Tray",
                    description = "Metal tray with divided compartments.",
                    price = 890.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Pastel Sticky Notes Cube",
                    description = "400 sheets in four rotating colors.",
                    price = 190.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Leather Travel Journal",
                    description = "200 pages of 100gsm paper.",
                    price = 990.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Classic Fountain Pen",
                    description = "Fine nib pen with ink converter.",
                    price = 1600.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Adjustable Reading Lamp",
                    description = "Rechargeable lamp with warm/cool modes.",
                    price = 1300.0
                )
            )
        )

        val gamingDen = Shelf(
            title = "Gaming Den",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Performance Gaming Laptop",
                    description = "RTX 4070, 16\" QHD 240 Hz display.",
                    price = 69900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Wireless Game Controller",
                    description = "Hall effect sticks with haptics.",
                    price = 3200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Immersive VR Headset",
                    description = "4K per eye resolution with tracking.",
                    price = 35900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Pro Gaming Chair",
                    description = "4D armrests with memory foam lumbar.",
                    price = 12900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "RGB Mechanical Keyboard",
                    description = "Optical switches and macro keys.",
                    price = 5200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Ultralight Gaming Mouse",
                    description = "55 g shell with 26K DPI sensor.",
                    price = 3400.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "USB Streaming Microphone",
                    description = "Cardioid condenser with pop filter.",
                    price = 4200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "4K Capture Card",
                    description = "HDMI 2.1 pass-through up to 120 Hz.",
                    price = 8900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "34\" Gaming Monitor",
                    description = "UWQHD, 165 Hz panel with HDR400.",
                    price = 22900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Compact Gaming Soundbar",
                    description = "Low-latency Bluetooth with sub-out.",
                    price = 5900.0
                )
            )
        )

        val petSupplies = Shelf(
            title = "Pet Supplies",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Grain-Free Dog Food 5kg",
                    description = "Salmon recipe with probiotics.",
                    price = 1290.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Clumping Cat Litter 10L",
                    description = "Low dust activated charcoal formula.",
                    price = 450.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Orthopedic Pet Bed",
                    description = "Memory foam base with washable cover.",
                    price = 2200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Durable Chew Toy Pack",
                    description = "Three textured rubber toys for heavy chewers.",
                    price = 650.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Sisal Scratching Post",
                    description = "80 cm tall post with top perch.",
                    price = 1500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Grooming Brush Kit",
                    description = "Deshedding tool and slicker brush combo.",
                    price = 980.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Airline Approved Pet Carrier",
                    description = "Ventilated, soft-sided carrier with strap.",
                    price = 1900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Automatic Pet Feeder",
                    description = "Schedule up to six precise meals.",
                    price = 3200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Pet Water Fountain",
                    description = "2L stainless fountain with triple filter.",
                    price = 1500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Training Treats Jar",
                    description = "Soft chicken bites in 500 g jar.",
                    price = 390.0
                )
            )
        )

        val babyAndKids = Shelf(
            title = "Baby & Kids",
            items = listOf(
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "City Stroller Compact",
                    description = "One-hand fold stroller with sun canopy.",
                    price = 8900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Convertible Car Seat",
                    description = "Rear and forward facing up to 25 kg.",
                    price = 10500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Wi-Fi Baby Monitor",
                    description = "1080p camera with two-way audio.",
                    price = 4200.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Cushioned Play Mat",
                    description = "Foldable EVA foam tiles with bag.",
                    price = 2500.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Anti-Colic Bottle Set",
                    description = "Four BPA-free bottles with nipples.",
                    price = 1900.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Multi-pocket Diaper Bag",
                    description = "Includes changing pad and stroller straps.",
                    price = 2100.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Learning Block Set",
                    description = "Wooden alphabet and number blocks.",
                    price = 1290.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Storybook Library Pack",
                    description = "10 illustrated bedtime stories.",
                    price = 990.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Booster Seat Portable",
                    description = "Foldable travel chair with straps.",
                    price = 2300.0
                ),
                ProductItem(
                    id = UUID.randomUUID().toString(),
                    name = "Travel Crib Lite",
                    description = "Mesh-sided crib with carry bag.",
                    price = 4500.0
                )
            )
        )

        return listOf(
            electronics,
            homeOffice,
            lifestyle,
            kitchenEssentials,
            outdoorGear,
            beautyCare,
            booksStationery,
            gamingDen,
            petSupplies,
            babyAndKids
        )
    }
}
