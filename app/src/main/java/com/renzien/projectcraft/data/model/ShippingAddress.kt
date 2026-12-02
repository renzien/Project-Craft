package com.renzien.projectcraft.data.model

data class ShippingAddress(
    val id: String = "",
    val label: String = "Home",
    val recipientName: String = "",
    val phone: String = "",
    val streetAddress: String = "",
    val city: String = "",
    val postalCode: String = "",
    val notes: String = "",
    val isDefault: Boolean = false
)

