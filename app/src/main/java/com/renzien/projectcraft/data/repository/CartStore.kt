package com.renzien.projectcraft.data.repository

import androidx.compose.runtime.mutableStateListOf
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.data.model.OrderItem

object CartStore {
    val items = mutableStateListOf<OrderItem>()

    val totalCount: Int
        get() = items.sumOf { it.quantity }

    val subtotal: Double
        get() = items.sumOf { it.price * it.quantity }

    fun addProduct(
        product: CraftProduct,
        quantity: Int = 1,
        variant: String = "Warm Sand"
    ) {
        val existingIndex = items.indexOfFirst {
            it.productId == product.id && it.variant == variant
        }
        if (existingIndex >= 0) {
            val current = items[existingIndex]
            items[existingIndex] = current.copy(quantity = current.quantity + quantity)
        } else {
            items.add(
                OrderItem(
                    productId = product.id,
                    title = product.title,
                    sellerId = product.sellerId,
                    sellerName = product.sellerName,
                    variant = variant,
                    price = product.price,
                    quantity = quantity,
                    imageUrl = product.imageUrl
                )
            )
        }
    }

    fun updateQuantity(productId: String, variant: String, delta: Int) {
        val index = items.indexOfFirst { it.productId == productId && it.variant == variant }
        if (index < 0) return
        val nextQty = items[index].quantity + delta
        if (nextQty <= 0) {
            items.removeAt(index)
        } else {
            items[index] = items[index].copy(quantity = nextQty)
        }
    }

    fun removeItem(productId: String, variant: String) {
        items.removeAll { it.productId == productId && it.variant == variant }
    }

    fun clear() {
        items.clear()
    }
}