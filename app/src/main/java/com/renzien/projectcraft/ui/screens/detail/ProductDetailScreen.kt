package com.renzien.projectcraft.ui.screens.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.ui.components.CraftBackButton
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.HoneyGold
import com.renzien.projectcraft.ui.theme.MutedStone
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.SoftIceSlate
import com.renzien.projectcraft.ui.theme.WarmClayWash
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import java.util.Locale

@Composable
fun ProductDetailScreen(
    product: CraftProduct,
    onBackClick: () -> Unit,
    onAddToCart: (quantity: Int, finish: String) -> Unit
) {
    val finishes = listOf(
        "Warm Sand" to Color(0xFFE7DFD3),
        "Terracotta" to CraftTerracotta,
        "Espresso" to DeepRoastDock,
        "Slate Blue" to SlateSky
    )
    var selectedFinish by remember { mutableStateOf(finishes.first().first) }
    var quantity by remember { mutableIntStateOf(1) }
    var isFavorite by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 112.dp)
        ) {
            // Hero Studio Photo Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(330.dp)
                    .background(SoftIceSlate)
            ) {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CraftBackButton(onClick = onBackClick)
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(CrispWhite)
                            .clickable { isFavorite = !isFavorite },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) CraftTerracotta else EspressoObsidian,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Elevated Warm Porcelain Sheet
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-24).dp)
                    .clip(RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                    .background(WarmPorcelain)
                    .padding(horizontal = 22.dp, vertical = 22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Title + Discount
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = EspressoObsidian,
                        modifier = Modifier.weight(1f)
                    )
                    if (product.originalPrice != null && product.originalPrice > product.price) {
                        val pct = (((product.originalPrice - product.price) / product.originalPrice) * 100).toInt()
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(DeepRoastDock)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "$pct% OFF",
                                style = MaterialTheme.typography.labelSmall,
                                color = WarmPorcelain
                            )
                        }
                    }
                }

                // Price & Rating
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "$${String.format(Locale.US, "%.2f", product.price)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = CraftTerracotta
                        )
                        if (product.originalPrice != null) {
                            Text(
                                text = "$${String.format(Locale.US, "%.2f", product.originalPrice)}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MutedStone,
                                textDecoration = TextDecoration.LineThrough
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = HoneyGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = String.format(Locale.US, "%.1f", product.rating),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = EspressoObsidian
                        )
                        Text(
                            text = "(${product.reviewCount} reviews)",
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmSlate
                        )
                    }
                }

                // Verified Maker Strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(CrispWhite)
                        .border(1.dp, PorcelainBorder, RoundedCornerShape(16.dp))
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(WarmClayWash),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = product.sellerName.take(2).uppercase(),
                            style = MaterialTheme.typography.titleMedium,
                            color = CraftTerracotta
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = product.sellerName,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = EspressoObsidian
                            )
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Verified",
                                tint = EmeraldShip,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Text(
                            text = "Verified Maker · Ships within 48h",
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmSlate
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .background(SoftIceSlate)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "Stock: ${product.stock}",
                            style = MaterialTheme.typography.labelSmall,
                            color = SlateSky
                        )
                    }
                }

                // Finish / Glaze Swatches
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Finish — $selectedFinish",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = EspressoObsidian
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        finishes.forEach { (name, color) ->
                            val active = selectedFinish == name
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .then(
                                        if (active) Modifier.border(2.dp, CraftTerracotta, CircleShape)
                                        else Modifier
                                    )
                                    .clickable { selectedFinish = name },
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(CircleShape)
                                        .background(color)
                                        .border(0.8.dp, PorcelainBorder, CircleShape)
                                )
                            }
                        }
                    }
                }

                // Description & Craft Highlights
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Description",
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoObsidian
                    )
                    Text(
                        text = product.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = WarmSlate
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(
                        "Handcrafted by verified independent studio",
                        "Packed safely for nationwide courier shipping",
                        "30-day Project Craft Buyer Protection included"
                    ).forEach { feature ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = null,
                                tint = EmeraldShip,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = feature,
                                style = MaterialTheme.typography.bodyMedium,
                                color = WarmSlate
                            )
                        }
                    }
                }
            }
        }

        // Sticky Deep Espresso Action Bar (Thumb Zone)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                .background(DeepRoastDock)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Quantity Stepper Pill
            Row(
                modifier = Modifier
                    .height(50.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(CrispWhite.copy(alpha = 0.12f))
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "-",
                    style = MaterialTheme.typography.titleLarge,
                    color = WarmPorcelain,
                    modifier = Modifier.clickable { if (quantity > 1) quantity-- }
                )
                Text(
                    text = quantity.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    color = WarmPorcelain
                )
                Text(
                    text = "+",
                    style = MaterialTheme.typography.titleLarge,
                    color = WarmPorcelain,
                    modifier = Modifier.clickable { if (quantity < product.stock.coerceAtLeast(1)) quantity++ }
                )
            }

            // Add to Cart CTA
            val totalItemPrice = product.price * quantity
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(CraftTerracotta)
                    .clickable { onAddToCart(quantity, selectedFinish) },
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.ShoppingBag,
                    contentDescription = null,
                    tint = CrispWhite,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Add to Cart · $${String.format(Locale.US, "%.0f", totalItemPrice)}",
                    style = MaterialTheme.typography.labelLarge,
                    color = CrispWhite
                )
            }
        }
    }
}