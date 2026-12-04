package com.renzien.projectcraft.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.CrispWhite
import com.renzien.projectcraft.ui.theme.DeepRoastDock
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.HoneyGold
import com.renzien.projectcraft.ui.theme.MutedStone
import com.renzien.projectcraft.ui.theme.PorcelainBorder
import com.renzien.projectcraft.ui.theme.WarmBorder
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate

/**
 * Logo Vektor Project Craft ("The Craft Knot": Interlocking C + P + 4-Point Spark)
 * Dirender persis mengikuti grid optik 120x120 dari Figma tanpa kotak pembungkus.
 */
@Composable
fun ProjectCraftMark(
    modifier: Modifier = Modifier,
    size: Dp = 140.dp,
    cColor: Color = CraftTerracotta,
    pColor: Color = EspressoObsidian,
    sparkColor: Color = HoneyGold
) {
    Canvas(modifier = modifier.size(size)) {
        val u = this.size.minDimension / 120f

        // 1. Outer "C" Craft Ribbon (center 58,60, radius 38)
        drawArc(
            color = cColor,
            startAngle = 72f,
            sweepAngle = 246f,
            useCenter = false,
            topLeft = Offset(20f * u, 22f * u),
            size = Size(76f * u, 76f * u),
            style = Stroke(width = 13f * u, cap = StrokeCap.Round)
        )

        // 2. Inner "P" Geometric Maker Mark
        val pPath = Path().apply {
            moveTo(50f * u, 79f * u)
            lineTo(50f * u, 42f * u)
            lineTo(70f * u, 42f * u)
            arcTo(
                rect = Rect(58f * u, 42f * u, 82f * u, 66f * u),
                startAngleDegrees = -90f,
                sweepAngleDegrees = 180f,
                forceMoveTo = false
            )
            lineTo(50f * u, 66f * u)
        }
        drawPath(
            path = pPath,
            color = pColor,
            style = Stroke(
                width = 12f * u,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // 3. 4-Point Artisan Spark Diamond at (88, 85)
        val cx = 88f * u
        val cy = 85f * u
        val r = 10.5f * u
        val sparkPath = Path().apply {
            moveTo(cx, cy - r)
            quadraticTo(cx + r * 0.14f, cy - r * 0.14f, cx + r, cy)
            quadraticTo(cx + r * 0.14f, cy + r * 0.14f, cx, cy + r)
            quadraticTo(cx - r * 0.14f, cy + r * 0.14f, cx - r, cy)
            quadraticTo(cx - r * 0.14f, cy - r * 0.14f, cx, cy - r)
            close()
        }
        drawPath(path = sparkPath, color = sparkColor)
    }
}

/**
 * Bintang 4-sudut mandiri (tanpa kotak pembungkus — sesuai prinsip Anti-Containeritis)
 */
@Composable
fun CraftSparkStar(
    modifier: Modifier = Modifier,
    size: Dp = 28.dp,
    color: Color = HoneyGold
) {
    Canvas(modifier = modifier.size(size)) {
        val cx = this.size.width / 2f
        val cy = this.size.height / 2f
        val r = this.size.minDimension / 2f
        val path = Path().apply {
            moveTo(cx, cy - r)
            quadraticTo(cx + r * 0.16f, cy - r * 0.16f, cx + r, cy)
            quadraticTo(cx + r * 0.16f, cy + r * 0.16f, cx, cy + r)
            quadraticTo(cx - r * 0.16f, cy + r * 0.16f, cx - r, cy)
            quadraticTo(cx - r * 0.16f, cy - r * 0.16f, cx, cy - r)
            close()
        }
        drawPath(path = path, color = color)
    }
}

@Composable
fun CraftBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(42.dp)
            .clip(CircleShape)
            .background(CrispWhite)
            .border(1.dp, PorcelainBorder, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
            contentDescription = "Back",
            tint = EspressoObsidian,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun CraftPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = CraftTerracotta,
    contentColor: Color = CrispWhite,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(999.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.5f),
            disabledContentColor = contentColor.copy(alpha = 0.8f)
        ),
        contentPadding = PaddingValues(vertical = 15.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = contentColor,
                strokeWidth = 2.4.dp,
                modifier = Modifier.size(20.dp)
            )
        } else {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}

@Composable
fun CraftOutlineDarkButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.2.dp, WarmBorder.copy(alpha = 0.7f)),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = WarmPorcelain),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun CraftTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = WarmSlate
        )
        Spacer(modifier = Modifier.height(6.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MutedStone
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = WarmSlate,
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = if (isPassword) {
                {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                            contentDescription = if (passwordVisible) "Hide password" else "Show password",
                            tint = MutedStone,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            } else null,
            singleLine = true,
            visualTransformation = if (isPassword && !passwordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = EspressoObsidian),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = CrispWhite,
                unfocusedContainerColor = CrispWhite,
                focusedBorderColor = CraftTerracotta,
                unfocusedBorderColor = PorcelainBorder,
                cursorColor = CraftTerracotta
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}