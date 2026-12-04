package com.renzien.projectcraft.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.renzien.projectcraft.data.model.UserProfile
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    val currentUserId: String?
        get() = auth.currentUser?.uid

    fun isLoggedIn(): Boolean = auth.currentUser != null

    suspend fun signUp(
        fullName: String,
        email: String,
        password: String,
        roleIntent: String
    ): Result<UserProfile> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email.trim(), password).await()
            val uid = result.user?.uid ?: throw Exception("Failed to retrieve user ID.")
            val firstName = fullName.trim().substringBefore(" ").ifBlank { "Craft" }

            val profile = UserProfile(
                uid = uid,
                fullName = fullName.trim(),
                email = email.trim(),
                roleIntent = roleIntent,
                activeMode = if (roleIntent == "sell") "seller" else "buyer",
                shopName = "$firstName's Craft Shop",
                isVerifiedMaker = true,
                createdAt = System.currentTimeMillis()
            )
            db.collection("users").document(uid).set(profile).await()
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(Exception(e.localizedMessage ?: "Sign up failed. Please try again."))
        }
    }

    suspend fun signIn(email: String, password: String): Result<UserProfile> {
        return try {
            val result = auth.signInWithEmailAndPassword(email.trim(), password).await()
            val uid = result.user?.uid ?: throw Exception("Failed to retrieve user ID.")
            val snapshot = db.collection("users").document(uid).get().await()
            val profile = snapshot.toObject(UserProfile::class.java) ?: UserProfile(
                uid = uid,
                fullName = result.user?.displayName ?: "Craft Member",
                email = email.trim(),
                shopName = "My Craft Shop"
            )
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(Exception(e.localizedMessage ?: "Invalid email or password."))
        }
    }

    suspend fun getCurrentUserProfile(): UserProfile? {
        val uid = currentUserId ?: return null
        return try {
            db.collection("users").document(uid).get().await().toObject(UserProfile::class.java)
        } catch (_: Exception) {
            null
        }
    }

    suspend fun sendPasswordReset(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email.trim()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(Exception(e.localizedMessage ?: "Failed to send reset email."))
        }
    }

    fun signOut() {
        auth.signOut()
    }
}