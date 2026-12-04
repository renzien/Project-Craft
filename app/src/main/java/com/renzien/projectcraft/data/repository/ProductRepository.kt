package com.renzien.projectcraft.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.renzien.projectcraft.data.model.CraftProduct
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ProductRepository(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val productsRef = db.collection("products")

    fun observeActiveProducts(): Flow<List<CraftProduct>> = callbackFlow {
        val listener = productsRef
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val list = snapshot?.documents
                    ?.mapNotNull { it.toObject(CraftProduct::class.java) }
                    ?.filter { it.isActive }
                    ?: emptyList()
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    suspend fun getProductById(productId: String): CraftProduct? {
        return try {
            productsRef.document(productId).get().await()
                .toObject(CraftProduct::class.java)
        } catch (_: Exception) {
            null
        }
    }

    suspend fun seedInitialProductsIfEmpty() {
        try {
            val existing = productsRef.limit(1).get().await()
            if (!existing.isEmpty) return

            val starterCrafts = listOf(
                CraftProduct(
                    id = "craft_pitcher_01",
                    sellerId = "seed_terra_studio",
                    sellerName = "Terra Studio",
                    title = "Minimalist Clay Pitcher",
                    category = "Ceramics",
                    condition = "Handmade",
                    price = 54.0,
                    originalPrice = 68.0,
                    stock = 6,
                    description = "Wheel-thrown stoneware pitcher with a tactile matte mineral glaze. Ideal for pour-over coffee, water, or botanicals.",
                    imageUrl = "https://images.unsplash.com/photo-1610701596007-11502861dcfa?auto=format&fit=crop&w=800&q=80",
                    rating = 4.9,
                    reviewCount = 184,
                    createdAt = System.currentTimeMillis() - 1000
                ),
                CraftProduct(
                    id = "craft_tote_02",
                    sellerId = "seed_loom_hide",
                    sellerName = "Loom & Hide",
                    title = "Cognac Leather Tote",
                    category = "Leather",
                    condition = "Handmade",
                    price = 88.0,
                    originalPrice = null,
                    stock = 5,
                    description = "Hand-stitched vegetable-tanned leather tote with brushed brass hardware. Structured everyday carry designed for all styles.",
                    imageUrl = "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?auto=format&fit=crop&w=800&q=80",
                    rating = 4.8,
                    reviewCount = 126,
                    createdAt = System.currentTimeMillis() - 2000
                ),
                CraftProduct(
                    id = "craft_lamp_03",
                    sellerId = "seed_oak_craft",
                    sellerName = "Oak & Craft",
                    title = "Oak & Linen Table Lamp",
                    category = "Lighting",
                    condition = "Handmade",
                    price = 118.0,
                    originalPrice = 140.0,
                    stock = 4,
                    description = "Sculpted solid white oak base paired with a warm pleated natural linen shade for calm, glare-free ambient lighting.",
                    imageUrl = "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=800&q=80",
                    rating = 4.9,
                    reviewCount = 92,
                    createdAt = System.currentTimeMillis() - 3000
                ),
                CraftProduct(
                    id = "craft_espresso_04",
                    sellerId = "seed_terra_studio",
                    sellerName = "Terra Studio",
                    title = "Speckled Espresso Pair",
                    category = "Coffee",
                    condition = "Handmade",
                    price = 42.0,
                    originalPrice = null,
                    stock = 9,
                    description = "Two hand-glazed speckled stoneware espresso cups resting on a smooth hand-oiled walnut serving tray.",
                    imageUrl = "https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=800&q=80",
                    rating = 4.8,
                    reviewCount = 148,
                    createdAt = System.currentTimeMillis() - 4000
                )
            )
            starterCrafts.forEach { product ->
                productsRef.document(product.id).set(product).await()
            }
        } catch (_: Exception) {
            // Abaikan bila offline; akan dicoba ulang saat kembali online
        }
    }

    fun observeSellerProducts(sellerId: String): Flow<List<CraftProduct>> = callbackFlow {
        val listener = productsRef
            .whereEqualTo("sellerId", sellerId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val list = snapshot?.documents
                    ?.mapNotNull { it.toObject(CraftProduct::class.java) }
                    ?.sortedByDescending { it.createdAt }
                    ?: emptyList()
                trySend(list)
            }
        awaitClose { listener.remove() }
    }

    suspend fun createListing(product: CraftProduct): Result<CraftProduct> {
        return try {
            val docRef = productsRef.document()
            val withId = product.copy(
                id = docRef.id,
                createdAt = System.currentTimeMillis()
            )
            docRef.set(withId).await()
            Result.success(withId)
        } catch (e: Exception) {
            Result.failure(Exception("Could not publish listing. Please check your connection."))
        }
    }
}