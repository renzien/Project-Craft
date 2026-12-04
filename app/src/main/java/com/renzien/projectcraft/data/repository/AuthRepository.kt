package com.renzien.projectcraft.data.repository

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthException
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

    private fun friendlyAuthError(e: Exception): String {
        if (e is FirebaseNetworkException) {
            return "No internet connection. Please check your network and try again."
        }
        if (e is FirebaseAuthException) {
            return when (e.errorCode) {
                "ERROR_INVALID_CREDENTIAL",
                "ERROR_WRONG_PASSWORD" ->
                    "Incorrect email or password. Please check your details and try again."
                "ERROR_USER_NOT_FOUND" ->
                    "No account found with this email. Tap Create Account to join."
                "ERROR_EMAIL_ALREADY_IN_USE" ->
                    "This email is already registered. Please sign in instead."
                "ERROR_INVALID_EMAIL" ->
                    "Please enter a valid email address (e.g., name@email.com)."
                "ERROR_WEAK_PASSWORD" ->
                    "Password is too weak. Please use at least 6 characters."
                "ERROR_TOO_MANY_REQUESTS" ->
                    "Too many failed attempts. Please wait a moment and try again."
                "ERROR_USER_DISABLED" ->
                    "This account has been disabled. Please contact support."
                else -> "Something went wrong. Please check your email and password."
            }
        }
        return "Something went wrong. Please try again."
    }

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
            Result.failure(Exception(friendlyAuthError(e)))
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
            Result.failure(Exception(friendlyAuthError(e)))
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

    suspend fun updateActiveMode(mode: String) {
        val uid = currentUserId ?: return
        try {
            db.collection("users").document(uid).update("activeMode", mode).await()
        } catch (_: Exception) { }
    }

    suspend fun sendPasswordReset(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email.trim()).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(Exception(friendlyAuthError(e)))
        }
    }

    fun signOut() {
        auth.signOut()
    }
}