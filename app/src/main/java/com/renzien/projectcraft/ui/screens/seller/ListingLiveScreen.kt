package com.renzien.projectcraft.ui.screens.seller

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.renzien.projectcraft.data.model.CraftProduct
import com.renzien.projectcraft.ui.components.CraftPrimaryButton
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.SoftIceSlate
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import java.util.Locale

@Composable
fun ListingLiveScreen(
    product: CraftProduct?,
    onViewStudioClick: () -> Unit,
    onListAnotherClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.padding(top = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Standalone Emerald Check Circle (Zero box-in-box!)
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Published",
                tint = EmeraldShip,
                modifier = Modifier.size(68.dp)
            )
            Text(
                text = "Your Craft Is Live!",
                style = MaterialTheme.typography.headlineMedium,
                color = EspressoObsidian
            )
            Text(
                text = "Buyers across Project Craft can now discover and purchase your item.",
                style = MaterialTheme.typography.bodyLarge,
                color = WarmSlate,
                textAlign = TextAlign.Center
            )

            if (product != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(CrispWhite)
                        .border(1.dp, PorcelainBorder, RoundedCornerShape(24.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    AsyncImage(
                        model = product.imageUrl,
                        contentDescription = product.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(175.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(SoftIceSlate)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = product.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = EspressoObsidian
                            )
                            Text(
                                text = "${product.category} · ${product.stock} in stock · Active",
                                style = MaterialTheme.typography.labelMedium,
                                color = WarmSlate
                            )
                        }
                        Text(
                            text = "$${String.format(Locale.US, "%.2f", product.price)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = CraftTerracotta
                        )
                    }
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            CraftPrimaryButton(
                text = "View in Seller Studio",
                containerColor = DeepRoastDock,
                onClick = onViewStudioClick
            )
            CraftPrimaryButton(
                text = "List Another Item",
                containerColor = CrispWhite,
                contentColor = EspressoObsidian,
                onClick = onListAnotherClick
            )
        }
    }
}