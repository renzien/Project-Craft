package com.renzien.projectcraft.data.model

data class UserProfile (
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val roleIntent: String = "both",
    val activeMode: String = "buyer",
    val shopName: String = "",
    val isVerifiedMarker: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)