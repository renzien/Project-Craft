package com.renzien.projectcraft.ui.screens.seller

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.ui.components.SellerBottomDock
import com.renzien.projectcraft.ui.theme.ApricotTint
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CraftTerracottaAccent
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EmeraldSoft
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.SoftIceSlate
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import java.util.Locale

@Composable
fun SellerStudioScreen(
    shopName: String,
    sellerProducts: List<CraftProduct>,
    canSwitchToBuyer: Boolean,
    onSwitchToBuyer: () -> Unit,
    onAddListingClick: () -> Unit,
    onOpenOrdersClick: () -> Unit,
    onOpenSettingsClick: () -> Unit
) {
    val estimatedInventoryValue = sellerProducts.sumOf { it.price * it.stock }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
    ) {
        LazyColumn(
            contentPadding = PaddingValues(bottom = 114.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Deep Espresso Seller Mode Header
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
                        .background(DeepRoastDock)
                        .statusBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "SELLER STUDIO",
                                style = MaterialTheme.typography.labelSmall,
                                color = CraftTerracottaAccent
                            )
                            Text(
                                text = shopName.ifBlank { "My Craft Shop" },
                                style = MaterialTheme.typography.titleLarge,
                                color = WarmPorcelain
                            )
                        }

                        if (canSwitchToBuyer) {
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(999.dp))
                                    .background(CrispWhite.copy(alpha = 0.14f))
                                    .clickable(onClick = onSwitchToBuyer)
                                    .padding(horizontal = 12.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SwapHoriz,
                                    contentDescription = "Switch to Buyer Mode",
                                    tint = WarmPorcelain,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "Buyer Mode",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = WarmPorcelain
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Active Inventory Value",
                                style = MaterialTheme.typography.labelMedium,
                                color = WarmPorcelain.copy(alpha = 0.65f)
                            )
                            Text(
                                text = "$${String.format(Locale.US, "%.2f", estimatedInventoryValue)}",
                                style = MaterialTheme.typography.displaySmall,
                                color = WarmPorcelain
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(EmeraldShip.copy(alpha = 0.24f))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "Live Shop",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldShip
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SellerKpiTile("${sellerProducts.size}", "Listings", Modifier.weight(1f))
                        SellerKpiTile("4.9", "Shop Rating", Modifier.weight(1f))
                        SellerKpiTile("${sellerProducts.sumOf { it.stock }}", "Total Stock", Modifier.weight(1f))
                    }
                }
            }

            // Primary CTA: + List New Craft Item
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .height(50.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(CraftTerracotta)
                        .clickable(onClick = onAddListingClick),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = null,
                        tint = CrispWhite,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(
                        text = "List New Craft Item",
                        style = MaterialTheme.typography.labelLarge,
                        color = CrispWhite
                    )
                }
            }

            // Shipment Alert Strip
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(SoftIceSlate)
                        .clickable(onClick = onOpenOrdersClick)
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.LocalShipping,
                        contentDescription = null,
                        tint = SlateSky,
                        modifier = Modifier.size(22.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Manage customer shipments",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = EspressoObsidian
                        )
                        Text(
                            text = "Update orders from Preparing to Shipped",
                            style = MaterialTheme.typography.labelMedium,
                            color = SlateSky
                        )
                    }
                }
            }

            // Active Listings Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Your Active Listings (${sellerProducts.size})",
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoObsidian
                    )
                }
            }

            if (sellerProducts.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(CrispWhite)
                            .border(1.dp, PorcelainBorder, RoundedCornerShape(20.dp))
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "No craft listings yet",
                            style = MaterialTheme.typography.titleMedium,
                            color = EspressoObsidian
                        )
                        Text(
                            text = "Tap the + button below to list your first item in under 60 seconds!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = WarmSlate
                        )
                    }
                }
            } else {
                items(sellerProducts, key = { it.id }) { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .background(CrispWhite)
                            .border(1.dp, PorcelainBorder, RoundedCornerShape(18.dp))
                            .padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        AsyncImage(
                            model = item.imageUrl,
                            contentDescription = item.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(54.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(SoftIceSlate)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = EspressoObsidian
                            )
                            Text(
                                text = "$${String.format(Locale.US, "%.2f", item.price)} · ${item.stock} in stock",
                                style = MaterialTheme.typography.labelMedium,
                                color = WarmSlate
                            )
                        }
                        val isLow = item.stock <= 2
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(if (isLow) ApricotTint else EmeraldSoft)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = if (isLow) "Low Stock" else "Active",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isLow) CraftTerracotta else EmeraldShip
                            )
                        }
                    }
                }
            }
        }

        // Seller Mode Bottom Dock (EXCLUSIVE '+' Quick List FAB!)
        SellerBottomDock(
            onStudioClick = { },
            onOrdersClick = onOpenOrdersClick,
            onAddListingClick = onAddListingClick,
            onListingsClick = { },
            onSettingsClick = onOpenSettingsClick,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}

@Composable
private fun SellerKpiTile(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(CrispWhite.copy(alpha = 0.09f))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = WarmPorcelain
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = WarmPorcelain.copy(alpha = 0.65f)
        )
    }
}