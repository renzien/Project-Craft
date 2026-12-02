package com.renzien.projectcraft.data.model

data class OrderItem(
    val productId: String = "",
    val title: String = "",
    val sellerId: String = "",
    val sellerName: String = "",
    val variant: String = "Standard",
    val price: Double = 0.0,
    val quantity: Int = 1,
    val imageUrl: String = ""
)

data class CraftOrder(
    val id: String = "",
    val orderCode: String = "",
    val buyerId: String = "",
    val sellerId: String = "",
    val sellerName: String = "",
    val items: List<OrderItem> = emptyList(),
    val subtotal: Double = 0.0,
    val discount: Double = 0.0,
    val total: Double = 0.0,
    val shippingAddress: ShippingAddress = ShippingAddress(),
    val paymentMethod: String = "Visa ending in 4829",
    val status: String = "Preparing",
    val trackingId: String = "",
    val courierName: String = "CraftPost Express",
    val estimatedDelivery: String = "Dec 5 - Dec 7",
    val createdAt: Long = System.currentTimeMillis(),
    val shippedAt: Long? = null
)