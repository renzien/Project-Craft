package com.renzien.projectcraft.data.model

data class CraftProduct(
    val id: String = "",
    val sellerId: String = "",
    val sellerName: String = "Terra Studio",
    val title: String = "",
    val category: String = "Ceramics",
    val condition: String = "Handmade",
    val price: Double = 0.0,
    val originalPrice: Double? = null,
    val stock: Int = 1,
    val description: String = "",
    val imageUrl: String = "",
    val rating: Double = 4.9,
    val reviewCount: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)