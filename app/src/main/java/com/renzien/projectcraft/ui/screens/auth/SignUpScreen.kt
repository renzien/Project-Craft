package com.renzien.projectcraft.ui.screens.auth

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.renzien.projectcraft.data.repository.AuthRepository
import com.renzien.projectcraft.ui.components.CraftBackButton
import com.renzien.projectcraft.ui.components.CraftPrimaryButton
import com.renzien.projectcraft.ui.components.CraftTextField
import com.renzien.projectcraft.ui.components.ProjectCraftMark
import com.renzien.projectcraft.ui.theme.ApricotTint
import com.renzien.projectcraft.ui.theme.CoralSoft
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.HoneyGold
import com.renzien.projectcraft.ui.theme.MutedStone
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.RustCoral
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import kotlinx.coroutines.launch

@Composable
fun SignUpScreen(
    authRepository: AuthRepository,
    onBackClick: () -> Unit,
    onSignUpSuccess: () -> Unit,
    onNavigateToSignIn: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("both") } // "shop" | "sell" | "both"
    var agreedToTerms by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val strengthScore = remember(password) {
        var score = 0
        if (password.length >= 6) score++
        if (password.length >= 8) score++
        if (password.any { it.isDigit() }) score++
        if (password.any { it.isUpperCase() || !it.isLetterOrDigit() }) score++
        score
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            // Top Bar: Back + Mini Project Craft Logo (sesuai revisi Figma)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CraftBackButton(onClick = onBackClick)
                ProjectCraftMark(size = 40.dp)
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Join Project Craft",
                    style = MaterialTheme.typography.headlineMedium,
                    color = EspressoObsidian
                )
                Text(
                    text = "Shop handcrafted finds and sell your own creations anytime — switch roles in one tap.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmSlate
                )
            }

            // Dual-Role Intent Selector
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "I plan to use Project Craft to...",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = WarmSlate
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val roles = listOf(
                        Triple("shop", "Shop", "Buy crafts"),
                        Triple("sell", "Sell", "Open shop"),
                        Triple("both", "Both", "Full access")
                    )
                    roles.forEach { (key, title, subtitle) ->
                        val active = selectedRole == key
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (active) ApricotTint else CrispWhite)
                                .border(
                                    width = if (active) 1.6.dp else 1.dp,
                                    color = if (active) CraftTerracotta else PorcelainBorder,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable { selectedRole = key }
                                .padding(vertical = 10.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (active) CraftTerracotta else EspressoObsidian
                            )
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (active) CraftTerracotta else MutedStone
                            )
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

            CraftTextField(
                label = "Full Name",
                value = fullName,
                onValueChange = { fullName = it; errorMessage = null },
                placeholder = "Your full name",
                leadingIcon = Icons.Rounded.Person
            )

            CraftTextField(
                label = "Email Address",
                value = email,
                onValueChange = { email = it; errorMessage = null },
                placeholder = "you@projectcraft.io",
                leadingIcon = Icons.Rounded.Email,
                keyboardType = KeyboardType.Email
            )

            CraftTextField(
                label = "Create Password",
                value = password,
                onValueChange = { password = it; errorMessage = null },
                placeholder = "Min. 6 characters",
                leadingIcon = Icons.Rounded.Lock,
                keyboardType = KeyboardType.Password,
                isPassword = true
            )

            // Live 4-bar Password Strength Meter
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                val activeColor = when {
                    strengthScore >= 3 -> EmeraldShip
                    strengthScore == 2 -> HoneyGold
                    else -> RustCoral
                }
                val strengthText = when {
                    password.isEmpty() -> ""
                    strengthScore >= 3 -> "Strong"
                    strengthScore == 2 -> "Fair"
                    else -> "Weak"
                }
                repeat(4) { index ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(4.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .background(if (index < strengthScore) activeColor else PorcelainBorder)
                    )
                }
                if (strengthText.isNotEmpty()) {
                    Text(
                        text = strengthText,
                        style = MaterialTheme.typography.labelSmall,
                        color = activeColor
                    )
                }
            }

            // Terms Checkbox
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { agreedToTerms = !agreedToTerms }
            ) {
                Checkbox(
                    checked = agreedToTerms,
                    onCheckedChange = { agreedToTerms = it },
                    colors = CheckboxDefaults.colors(checkedColor = CraftTerracotta)
                )
                Text(
                    text = "I agree to Project Craft's Terms of Service & Community Seller Guidelines.",
                    style = MaterialTheme.typography.labelMedium,
                    color = WarmSlate
                )
            }

            CraftPrimaryButton(
                text = "Create Account",
                isLoading = isLoading,
                onClick = {
                    when {
                        fullName.isBlank() -> errorMessage = "Please enter your full name."
                        !email.contains("@") -> errorMessage = "Please enter a valid email address."
                        password.length < 6 -> errorMessage = "Password must be at least 6 characters."
                        !agreedToTerms -> errorMessage = "Please accept the Terms of Service."
                        else -> {
                            scope.launch {
                                isLoading = true
                                errorMessage = null
                                val result = authRepository.signUp(fullName, email, password, selectedRole)
                                isLoading = false
                                result.onSuccess { onSignUpSuccess() }
                                    .onFailure { errorMessage = it.message }
                            }
                        }
                    }
                }
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account? ",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmSlate
            )
            Text(
                text = "Sign In",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = CraftTerracotta,
                modifier = Modifier.clickable(onClick = onNavigateToSignIn)
            )
        }
    }
}