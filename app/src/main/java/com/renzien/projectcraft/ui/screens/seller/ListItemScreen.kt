package com.renzien.projectcraft.ui.screens.seller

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.data.repository.ProductRepository
import com.renzien.projectcraft.ui.components.CraftPrimaryButton
import com.renzien.projectcraft.ui.theme.CoralSoft
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.MutedStone
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.RustCoral
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.SoftIceSlate
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import kotlinx.coroutines.launch
import java.util.Locale

@Composable
fun ListItemScreen(
    sellerId: String,
    sellerName: String,
    productRepository: ProductRepository,
    onCloseClick: () -> Unit,
    onPublishSuccess: (CraftProduct) -> Unit
) {
    val presetPhotos = listOf(
        "https://images.unsplash.com/photo-1514228742587-6b1558fcca3d?auto=format&fit=crop&w=800&q=80",
        "https://images.unsplash.com/photo-1610701596007-11502861dcfa?auto=format&fit=crop&w=800&q=80",
        "https://images.unsplash.com/photo-1590874103328-eac38a683ce7?auto=format&fit=crop&w=800&q=80",
        "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?auto=format&fit=crop&w=800&q=80"
    )
    val categories = listOf("Ceramics", "Leather", "Lighting", "Coffee", "Home")

    var selectedPhoto by remember { mutableStateOf(presetPhotos.first()) }
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Ceramics") }
    var priceText by remember { mutableStateOf("") }
    var stockText by remember { mutableStateOf("5") }
    var description by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val parsedPrice = priceText.toDoubleOrNull() ?: 0.0
    val estimatedPayout = parsedPrice * 0.95

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 104.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(CrispWhite)
                        .border(1.dp, PorcelainBorder, CircleShape)
                        .clickable(onClick = onCloseClick),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close",
                        tint = EspressoObsidian,
                        modifier = Modifier.size(18.dp)
                    )
                }
                Text(
                    text = "List an Item",
                    style = MaterialTheme.typography.titleLarge,
                    color = EspressoObsidian
                )
                Text(
                    text = "Draft",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = CraftTerracotta,
                    modifier = Modifier.clickable(onClick = onCloseClick)
                )
            }

            // Cover Photo Quick Picker
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Choose Cover Photo",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = EspressoObsidian
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(presetPhotos) { url ->
                        val active = selectedPhoto == url
                        Box(
                            modifier = Modifier
                                .size(82.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .border(
                                    width = if (active) 2.2.dp else 1.dp,
                                    color = if (active) CraftTerracotta else PorcelainBorder,
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .clickable { selectedPhoto = url }
                        ) {
                            AsyncImage(
                                model = url,
                                contentDescription = "Craft Photo",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            if (active) {
                                Box(
                                    modifier = Modifier
                                        .padding(6.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(DeepRoastDock)
                                        .padding(horizontal = 7.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "Cover",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = WarmPorcelain
                                    )
                                }
                            }
                        }
                    }
                }
            }

            errorMessage?.let { msg ->
                Text(
                    text = msg,
                    style = MaterialTheme.typography.bodyMedium,
                    color = RustCoral,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(CoralSoft)
                        .padding(12.dp)
                )
            }

            SimpleInput("Item Title", title, { title = it; errorMessage = null }, "e.g., Speckled Espresso Cup Pair")

            // Category Pills
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Category",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = WarmSlate
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { cat ->
                        val active = category == cat
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(999.dp))
                                .background(if (active) DeepRoastDock else CrispWhite)
                                .border(1.dp, if (active) DeepRoastDock else PorcelainBorder, RoundedCornerShape(999.dp))
                                .clickable { category = cat }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = cat,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (active) WarmPorcelain else EspressoObsidian
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SimpleInput(
                    label = "Price (USD)",
                    value = priceText,
                    onValueChange = { priceText = it; errorMessage = null },
                    placeholder = "42.00",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.weight(1f)
                )
                SimpleInput(
                    label = "Stock Qty",
                    value = stockText,
                    onValueChange = { stockText = it; errorMessage = null },
                    placeholder = "5",
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )
            }

            SimpleInput(
                label = "Description",
                value = description,
                onValueChange = { description = it; errorMessage = null },
                placeholder = "Describe materials, dimensions, and craftsmanship...",
                singleLine = false
            )

            // Live Transparent Payout Preview (Standalone cardboard box icon — NO box-in-box!)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(SoftIceSlate)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Inventory2,
                    contentDescription = null,
                    tint = SlateSky,
                    modifier = Modifier.size(22.dp)
                )
                Column {
                    Text(
                        text = "Estimated Payout: $${String.format(Locale.US, "%.2f", estimatedPayout)}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = EspressoObsidian
                    )
                    Text(
                        text = "Standard craft shipping · 5% marketplace fee",
                        style = MaterialTheme.typography.labelMedium,
                        color = SlateSky
                    )
                }
            }
        }

        // Sticky Publish CTA
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(WarmPorcelain)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            CraftPrimaryButton(
                text = "Publish Listing",
                isLoading = isLoading,
                onClick = {
                    val price = priceText.toDoubleOrNull()
                    val stock = stockText.toIntOrNull()
                    when {
                        title.isBlank() -> errorMessage = "Please enter an item title."
                        price == null || price <= 0.0 -> errorMessage = "Please enter a valid price above $0."
                        stock == null || stock <= 0 -> errorMessage = "Please enter at least 1 item in stock."
                        description.isBlank() -> errorMessage = "Please add a short description for buyers."
                        else -> {
                            scope.launch {
                                isLoading = true
                                val newProduct = CraftProduct(
                                    sellerId = sellerId,
                                    sellerName = sellerName.ifBlank { "Independent Maker" },
                                    title = title.trim(),
                                    category = category,
                                    condition = "Handmade",
                                    price = price,
                                    stock = stock,
                                    description = description.trim(),
                                    imageUrl = selectedPhoto,
                                    rating = 5.0,
                                    reviewCount = 0,
                                    isActive = true
                                )
                                val result = productRepository.createListing(newProduct)
                                isLoading = false
                                result.onSuccess { saved -> onPublishSuccess(saved) }
                                    .onFailure { errorMessage = it.message }
                            }
                        }
                    }
                }
            )
        }
    }
}

@Composable
private fun SimpleInput(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = WarmSlate
        )
        Spacer(modifier = Modifier.height(5.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(text = placeholder, style = MaterialTheme.typography.bodyLarge, color = MutedStone)
            },
            singleLine = singleLine,
            minLines = if (singleLine) 1 else 3,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = EspressoObsidian),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CrispWhite,
                unfocusedContainerColor = CrispWhite,
                focusedBorderColor = CraftTerracotta,
                unfocusedBorderColor = PorcelainBorder
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}