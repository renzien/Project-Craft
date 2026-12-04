package com.renzien.projectcraft.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.WarmPorcelain

@Composable
fun SellerBottomDock(
    activeTab: String = "studio",
    onStudioClick: () -> Unit,
    onOrdersClick: () -> Unit,
    onAddListingClick: () -> Unit,
    onListingsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .height(78.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(66.dp)
                .shadow(14.dp, RoundedCornerShape(33.dp))
                .clip(RoundedCornerShape(33.dp))
                .background(DeepRoastDock)
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SellerDockTab(
                label = "Studio",
                icon = if (activeTab == "studio") Icons.Rounded.Storefront else Icons.Outlined.Storefront,
                isActive = activeTab == "studio",
                onClick = onStudioClick
            )
            SellerDockTab(
                label = "Orders",
                icon = if (activeTab == "orders") Icons.Rounded.Inventory2 else Icons.Outlined.Inventory2,
                isActive = activeTab == "orders",
                onClick = onOrdersClick
            )
            Spacer(modifier = Modifier.width(56.dp))
            SellerDockTab(
                label = "Listings",
                icon = if (activeTab == "listings") Icons.Rounded.GridView else Icons.Outlined.GridView,
                isActive = activeTab == "listings",
                onClick = onListingsClick
            )
            SellerDockTab(
                label = "Settings",
                icon = if (activeTab == "settings") Icons.Rounded.Person else Icons.Outlined.Person,
                isActive = activeTab == "settings",
                onClick = onSettingsClick
            )
        }

        // Elevated Center Terracotta "+" Quick List FAB (Seller Mode ONLY!)
        Box(
            modifier = Modifier
                .size(58.dp)
                .align(Alignment.TopCenter)
                .shadow(10.dp, CircleShape)
                .clip(CircleShape)
                .background(CraftTerracotta)
                .border(4.dp, WarmPorcelain, CircleShape)
                .clickable(onClick = onAddListingClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = "List New Craft Item",
                tint = CrispWhite,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun SellerDockTab(
    label: String,
    icon: ImageVector,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val tint = if (isActive) WarmPorcelain else WarmPorcelain.copy(alpha = 0.55f)
    Column(
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(21.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 10.sp,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                letterSpacing = 0.sp
            ),
            color = tint
        )
    }
}