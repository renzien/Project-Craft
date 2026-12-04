package com.renzien.projectcraft.ui.screens.splash

import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.renzien.projectcraft.ui.components.CraftOutlineDarkButton
import com.renzien.projectcraft.ui.components.CraftPrimaryButton
import com.renzien.projectcraft.ui.components.CraftSparkStar
import com.renzien.projectcraft.ui.components.ProjectCraftMark
import com.renzien.projectcraft.ui.theme.CraftTerracottaAccent
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.HoneyGold
import com.renzien.projectcraft.ui.theme.SlateSky
import com.renzien.projectcraft.ui.theme.SoftIceSlate
import com.renzien.projectcraft.ui.theme.WarmClayWash
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate

@Composable
fun SplashScreen(
    onGetStartedClick: () -> Unit,
    onSignInClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
    ) {
        // Subtle ambient warm-cool studio orbs (Ref 1 Ice Slate + Ref 2 Warm Clay)
        Box(
            modifier = Modifier
                .size(280.dp)
                .align(Alignment.TopEnd)
                .offset(x = 70.dp, y = (-40).dp)
                .clip(CircleShape)
                .background(SoftIceSlate)
        )
        Box(
            modifier = Modifier
                .size(240.dp)
                .align(Alignment.CenterStart)
                .offset(x = (-75).dp, y = (-30).dp)
                .clip(CircleShape)
                .background(WarmClayWash)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Brand Splash Art Area (Clean standalone logo, zero clutter!)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(contentAlignment = Alignment.Center) {
                    ProjectCraftMark(size = 152.dp)
                    CraftSparkStar(
                        size = 18.dp,
                        color = CraftTerracottaAccent,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = 26.dp, y = (-12).dp)
                    )
                    CraftSparkStar(
                        size = 13.dp,
                        color = SlateSky,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .offset(x = (-24).dp, y = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = "Project Craft",
                    style = MaterialTheme.typography.displaySmall.copy(fontSize = 36.sp),
                    color = EspressoObsidian
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Discover handcrafted essentials or launch your own artisan storefront in minutes.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = WarmSlate,
                    textAlign = TextAlign.Center
                )
            }

            // Bottom Deep Espresso Sheet (Ref 2 split sheet + standalone golden star)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp))
                    .background(DeepRoastDock)
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp, vertical = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    CraftSparkStar(size = 30.dp, color = HoneyGold)
                    Column {
                        Text(
                            text = "Welcome to your",
                            style = MaterialTheme.typography.bodyLarge,
                            color = WarmPorcelain.copy(alpha = 0.88f)
                        )
                        Text(
                            text = buildAnnotatedString {
                                withStyle(
                                    SpanStyle(
                                        color = CraftTerracottaAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append("favorite ")
                                }
                                withStyle(
                                    SpanStyle(
                                        color = WarmPorcelain,
                                        fontWeight = FontWeight.Bold
                                    )
                                ) {
                                    append("craft community.")
                                }
                            },
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                CraftPrimaryButton(
                    text = "Get Started",
                    onClick = onGetStartedClick
                )
                CraftOutlineDarkButton(
                    text = "Sign In",
                    onClick = onSignInClick
                )

                // Clean pagination dots
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .width(22.dp)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(CraftTerracottaAccent)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(WarmPorcelain.copy(alpha = 0.3f))
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(WarmPorcelain.copy(alpha = 0.3f))
                    )
                }
            }
        }
    }
}