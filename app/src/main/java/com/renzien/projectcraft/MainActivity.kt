package com.renzien.projectcraft

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.renzien.projectcraft.navigation.AppNavGraph
import com.renzien.projectcraft.ui.theme.ProjectCraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectCraftTheme {
                AppNavGraph()
            }
        }
    }
}