package com.renzien.projectcraft.ui.screens.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.ui.components.BuyerBottomDock
import com.renzien.projectcraft.ui.screens.home.ProductGridCard
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.MutedStone
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate

@Composable
fun ExploreScreen(
    products: List<CraftProduct>,
    cartCount: Int,
    onProductClick: (String) -> Unit,
    onQuickAddToCart: (CraftProduct) -> Unit,
    onTabSelected: (String) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    val categories = listOf("All", "Ceramics", "Leather", "Lighting", "Coffee")

    val filtered = remember(products, query, selectedCategory) {
        products.filter { item ->
            val matchCategory = selectedCategory == "All" ||
                    item.category.equals(selectedCategory, ignoreCase = true)
            val matchQuery = query.isBlank() ||
                    item.title.contains(query, ignoreCase = true) ||
                    item.sellerName.contains(query, ignoreCase = true) ||
                    item.category.contains(query, ignoreCase = true)
            matchCategory && matchQuery
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 110.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            item(span = { GridItemSpan(2) }) {
                Text(
                    text = "Explore",
                    style = MaterialTheme.typography.headlineMedium,
                    color = EspressoObsidian
                )
            }

            // Live Search Input
            item(span = { GridItemSpan(2) }) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = {
                        Text(
                            text = "Search ceramics, leather, lamps...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MutedStone
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = WarmSlate
                        )
                    },
                    trailingIcon = if (query.isNotEmpty()) {
                        {
                            IconButton(onClick = { query = "" }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Clear",
                                    tint = WarmSlate
                                )
                            }
                        }
                    } else null,
                    singleLine = true,
                    shape = RoundedCornerShape(999.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CrispWhite,
                        unfocusedContainerColor = CrispWhite,
                        focusedBorderColor = CraftTerracotta,
                        unfocusedBorderColor = PorcelainBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Unisex Category Filter Pills
            item(span = { GridItemSpan(2) }) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        val active = selectedCategory == cat
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(if (active) DeepRoastDock else CrispWhite)
                                .border(
                                    1.dp,
                                    if (active) DeepRoastDock else PorcelainBorder,
                                    RoundedCornerShape(999.dp)
                                )
                                .clickable { selectedCategory = cat }
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = cat,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
                                color = if (active) WarmPorcelain else WarmSlate
                            )
                        }
                    }
                }
            }

            // Featured Makers Strip
            item(span = { GridItemSpan(2) }) {
                val makers = listOf(
                    Triple("TS", "Terra Studio", CraftTerracotta),
                    Triple("LH", "Loom & Hide", SlateSky),
                    Triple("OC", "Oak & Craft", EmeraldShip)
                )
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Featured Makers",
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoObsidian
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        makers.forEach { (initials, name, color) ->
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(CrispWhite)
                                    .border(1.dp, PorcelainBorder, RoundedCornerShape(16.dp))
                                    .clickable { query = name }
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(26.dp)
                                            .clip(CircleShape)
                                            .background(color),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = initials,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = CrispWhite
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = "Verified",
                                        tint = EmeraldShip,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Text(
                                    text = name,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = EspressoObsidian
                                )
                            }
                        }
                    }
                }
            }

            // Results Header
            item(span = { GridItemSpan(2) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Popular Now",
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoObsidian
                    )
                    Text(
                        text = "${filtered.size} crafts",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmSlate
                    )
                }
            }

            items(filtered, key = { it.id }) { product ->
                ProductGridCard(
                    product = product,
                    onClick = { onProductClick(product.id) },
                    onQuickAdd = { onQuickAddToCart(product) }
                )
            }
        }

        BuyerBottomDock(
            activeRoute = "explore",
            cartCount = cartCount,
            onTabSelected = onTabSelected,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}