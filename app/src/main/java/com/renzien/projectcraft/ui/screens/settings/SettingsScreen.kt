package com.renzien.projectcraft.ui.screens.settings

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.renzien.projectcraft.data.model.UserProfile
import com.renzien.projectcraft.ui.components.BuyerBottomDock
import com.renzien.projectcraft.ui.components.SellerBottomDock
import com.renzien.projectcraft.ui.theme.CoralSoft
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CraftTerracottaAccent
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.MutedStone
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.RustCoral
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.WarmClayWash
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate

@Composable
fun SettingsScreen(
    profile: UserProfile?,
    isSellerMode: Boolean,
    sellerListingCount: Int,
    cartCount: Int,
    onToggleWorkspaceMode: (Boolean) -> Unit,
    onOpenBuyerHome: () -> Unit,
    onOpenSellerStudio: () -> Unit,
    onAddListingClick: () -> Unit,
    onOpenOrders: () -> Unit,
    onOpenAddresses: () -> Unit,
    onSignOut: () -> Unit,
    onTabSelected: (String) -> Unit
) {
    var alertsEnabled by remember { mutableStateOf(true) }
    val displayName = profile?.fullName?.ifBlank { "Craft Member" } ?: "Craft Member"
    val displayEmail = profile?.email?.ifBlank { "member@projectcraft.io" } ?: "member@projectcraft.io"
    val roleIntent = profile?.roleIntent ?: "both"
    val canSwitchRoles = roleIntent == "both"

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
                .padding(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 118.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Settings",
                style = MaterialTheme.typography.headlineMedium,
                color = EspressoObsidian
            )

            // Profile Card
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CrispWhite)
                    .border(1.dp, PorcelainBorder, RoundedCornerShape(20.dp))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(WarmClayWash),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = displayName.take(1).uppercase(),
                        style = MaterialTheme.typography.titleLarge,
                        color = CraftTerracotta
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = displayName,
                        style = MaterialTheme.typography.titleMedium,
                        color = EspressoObsidian
                    )
                    Text(
                        text = "$displayEmail · ${
                            when (roleIntent) {
                                "sell" -> "Seller Account"
                                "shop" -> "Buyer Account"
                                else -> "Buyer & Maker"
                            }
                        }",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmSlate
                    )
                }
            }

            // Hero Dual-Role Workspace Switcher — toggles IN-PLACE without leaving Settings!
            if (canSwitchRoles) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(DeepRoastDock)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "WORKSPACE MODE",
                            style = MaterialTheme.typography.labelSmall,
                            color = CraftTerracottaAccent
                        )
                        Text(
                            text = if (isSellerMode) "Seller Active" else "Buyer Active",
                            style = MaterialTheme.typography.labelSmall,
                            color = WarmPorcelain.copy(alpha = 0.85f)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(999.dp))
                            .background(CrispWhite.copy(alpha = 0.1f))
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val buyerActive = !isSellerMode
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(999.dp))
                                .then(if (buyerActive) Modifier.background(CrispWhite) else Modifier)
                                .clickable { if (isSellerMode) onToggleWorkspaceMode(false) }
                                .padding(vertical = 9.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ShoppingBag,
                                contentDescription = null,
                                tint = if (buyerActive) EspressoObsidian else WarmPorcelain,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(
                                text = "Buyer Mode",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (buyerActive) EspressoObsidian else WarmPorcelain
                            )
                        }

                        val sellerActive = isSellerMode
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(999.dp))
                                .then(if (sellerActive) Modifier.background(CrispWhite) else Modifier)
                                .clickable { if (!isSellerMode) onToggleWorkspaceMode(true) }
                                .padding(vertical = 9.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Storefront,
                                contentDescription = null,
                                tint = if (sellerActive) EspressoObsidian else WarmPorcelain,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(
                                text = "Seller Studio",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (sellerActive) EspressoObsidian else WarmPorcelain
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = if (isSellerMode) onOpenSellerStudio else onOpenBuyerHome),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isSellerMode) {
                                "$sellerListingCount Active Listings · Open Seller Studio"
                            } else {
                                "Browse curated crafts · Open Home Marketplace"
                            },
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmPorcelain.copy(alpha = 0.9f)
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = null,
                            tint = CraftTerracottaAccent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            // Group 1: Marketplace & Orders (Standalone icons — ZERO box-in-box!)
            Text(
                text = "MARKETPLACE & ORDERS",
                style = MaterialTheme.typography.labelSmall,
                color = MutedStone
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CrispWhite)
                    .border(1.dp, PorcelainBorder, RoundedCornerShape(20.dp))
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                SettingsRowItem(
                    icon = Icons.Outlined.Inventory2,
                    iconTint = CraftTerracotta,
                    title = "My Orders & Sales",
                    subtitle = "Track shipments & delivery status",
                    onClick = onOpenOrders
                )
                HorizontalDivider(color = PorcelainBorder)
                SettingsRowItem(
                    icon = Icons.Outlined.LocationOn,
                    iconTint = SlateSky,
                    title = "Shipping Addresses",
                    subtitle = "Manage your delivery destinations",
                    onClick = onOpenAddresses
                )
                HorizontalDivider(color = PorcelainBorder)
                SettingsRowItem(
                    icon = Icons.Outlined.CreditCard,
                    iconTint = EmeraldShip,
                    title = "Payment & Payouts",
                    subtitle = "Visa 4829 · Seller payout ready",
                    onClick = { }
                )
            }

            // Group 2: Preferences & Security (Standalone icons — ZERO box-in-box!)
            Text(
                text = "PREFERENCES & SECURITY",
                style = MaterialTheme.typography.labelSmall,
                color = MutedStone
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(CrispWhite)
                    .border(1.dp, PorcelainBorder, RoundedCornerShape(20.dp))
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = null,
                        tint = CraftTerracotta,
                        modifier = Modifier.size(22.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Order & Offer Alerts",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = EspressoObsidian
                        )
                        Text(
                            text = "Buying & selling updates",
                            style = MaterialTheme.typography.labelMedium,
                            color = WarmSlate
                        )
                    }
                    Switch(
                        checked = alertsEnabled,
                        onCheckedChange = { alertsEnabled = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = CrispWhite,
                            checkedTrackColor = CraftTerracotta
                        )
                    )
                }
                HorizontalDivider(color = PorcelainBorder)
                SettingsRowItem(
                    icon = Icons.Outlined.Language,
                    iconTint = SlateSky,
                    title = "Language & Currency",
                    subtitle = "English (US) · USD ($)",
                    onClick = { }
                )
                HorizontalDivider(color = PorcelainBorder)
                SettingsRowItem(
                    icon = Icons.Outlined.VerifiedUser,
                    iconTint = EspressoObsidian,
                    title = "Privacy & Security",
                    subtitle = "Firebase Auth protected",
                    onClick = { }
                )
            }

            // Sign Out Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CoralSoft)
                    .clickable(onClick = onSignOut)
                    .padding(vertical = 14.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Sign Out",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = RustCoral
                )
            }
        }

        // Seamless animated morph between Buyer 4-tab dock and Seller (+) dock!
        AnimatedContent(
            targetState = isSellerMode,
            transitionSpec = { fadeIn(tween(240)) togetherWith fadeOut(tween(180)) },
            label = "BottomDockMorph",
            modifier = Modifier.align(Alignment.BottomCenter)
        ) { sellerActive ->
            if (sellerActive) {
                SellerBottomDock(
                    activeTab = "settings",
                    onStudioClick = onOpenSellerStudio,
                    onOrdersClick = onOpenOrders,
                    onAddListingClick = onAddListingClick,
                    onListingsClick = onOpenSellerStudio,
                    onSettingsClick = { }
                )
            } else {
                BuyerBottomDock(
                    activeRoute = "settings",
                    cartCount = cartCount,
                    onTabSelected = onTabSelected
                )
            }
        }
    }
}

@Composable
private fun SettingsRowItem(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = iconTint,
            modifier = Modifier.size(22.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = EspressoObsidian
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelMedium,
                color = WarmSlate
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
            contentDescription = null,
            tint = MutedStone,
            modifier = Modifier.size(20.dp)
        )
    }
}