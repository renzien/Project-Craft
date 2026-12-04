package com.renzien.projectcraft.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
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
import com.renzien.projectcraft.ui.theme.CoralSoft
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EmeraldShip
import com.renzien.projectcraft.ui.theme.EmeraldSoft
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.RustCoral
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.SoftIceSlate
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate
import kotlinx.coroutines.launch

@Composable
fun SignInScreen(
    authRepository: AuthRepository,
    onBackClick: () -> Unit,
    onSignInSuccess: () -> Unit,
    onNavigateToSignUp: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var keepSignedIn by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var infoMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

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
        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            // Top Bar: Back + Mini Project Craft Logo
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CraftBackButton(onClick = onBackClick)
                ProjectCraftMark(size = 40.dp)
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Welcome back",
                    style = MaterialTheme.typography.headlineMedium,
                    color = EspressoObsidian
                )
                Text(
                    text = "Sign in to explore curated handmade goods or check in on your seller studio.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmSlate
                )
            }

            // Inline Error / Info Banner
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
            infoMessage?.let { msg ->
                Text(
                    text = msg,
                    style = MaterialTheme.typography.bodyMedium,
                    color = EmeraldShip,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(EmeraldSoft)
                        .padding(12.dp)
                )
            }

            CraftTextField(
                label = "Email Address",
                value = email,
                onValueChange = { email = it; errorMessage = null },
                placeholder = "you@projectcraft.io",
                leadingIcon = Icons.Rounded.Email,
                keyboardType = KeyboardType.Email
            )

            CraftTextField(
                label = "Password",
                value = password,
                onValueChange = { password = it; errorMessage = null },
                placeholder = "Enter your password",
                leadingIcon = Icons.Rounded.Lock,
                keyboardType = KeyboardType.Password,
                isPassword = true
            )

            // Keep signed in & Forgot Password
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { keepSignedIn = !keepSignedIn }
                ) {
                    Checkbox(
                        checked = keepSignedIn,
                        onCheckedChange = { keepSignedIn = it },
                        colors = CheckboxDefaults.colors(checkedColor = CraftTerracotta)
                    )
                    Text(
                        text = "Keep me signed in",
                        style = MaterialTheme.typography.labelMedium,
                        color = WarmSlate
                    )
                }
                Text(
                    text = "Forgot password?",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = CraftTerracotta,
                    modifier = Modifier.clickable {
                        if (email.isBlank()) {
                            errorMessage = "Please enter your email first to reset password."
                        } else {
                            scope.launch {
                                val res = authRepository.sendPasswordReset(email)
                                res.onSuccess {
                                    errorMessage = null
                                    infoMessage = "Password reset link sent to $email."
                                }.onFailure {
                                    errorMessage = it.message
                                }
                            }
                        }
                    }
                )
            }

            // Sign In CTA (Deep Espresso)
            CraftPrimaryButton(
                text = "Sign In",
                containerColor = DeepRoastDock,
                isLoading = isLoading,
                onClick = {
                    if (email.isBlank() || password.length < 6) {
                        errorMessage = "Please enter a valid email and password (min 6 chars)."
                        return@CraftPrimaryButton
                    }
                    scope.launch {
                        isLoading = true
                        errorMessage = null
                        val result = authRepository.signIn(email, password)
                        isLoading = false
                        result.onSuccess { onSignInSuccess() }
                            .onFailure { errorMessage = it.message }
                    }
                }
            )

            // Trust Banner
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(SoftIceSlate)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.VerifiedUser,
                    contentDescription = null,
                    tint = SlateSky,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Buyer Protection & Verified Maker Payouts",
                    style = MaterialTheme.typography.labelMedium,
                    color = SlateSky
                )
            }
        }

        // Bottom Prompt
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "New to Project Craft? ",
                style = MaterialTheme.typography.bodyMedium,
                color = WarmSlate
            )
            Text(
                text = "Create Account",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = CraftTerracotta,
                modifier = Modifier.clickable(onClick = onNavigateToSignUp)
            )
        }
    }
}