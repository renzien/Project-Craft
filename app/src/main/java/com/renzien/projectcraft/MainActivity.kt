package com.renzien.projectcraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.renzien.projectcraft.ui.theme.CraftTerracotta
import com.renzien.projectcraft.ui.theme.EspressoObsidian
import com.renzien.projectcraft.ui.theme.ProjectCraftTheme
import com.renzien.projectcraft.ui.theme.WarmPorcelain
import com.renzien.projectcraft.ui.theme.WarmSlate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectCraftTheme {
                SetupCheckScreen()
            }
        }
    }
}

@Composable
fun SetupCheckScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmPorcelain)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Project Craft",
            style = MaterialTheme.typography.displaySmall,
            color = EspressoObsidian
        )
        Text(
            text = "Theme & Quicksand Ready!",
            style = MaterialTheme.typography.bodyLarge,
            color = CraftTerracotta,
            modifier = Modifier.padding(top = 8.dp)
        )
        Text(
            text = "Renzien Interactive · Step 1 Complete",
            style = MaterialTheme.typography.labelMedium,
            color = WarmSlate,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SetupCheckPreview() {
    ProjectCraftTheme {
        SetupCheckScreen()
    }
}