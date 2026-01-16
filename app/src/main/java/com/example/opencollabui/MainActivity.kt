package com.example.opencollabui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel // Important import
import com.example.opencollabui.ui.ExploreScreen

import com.example.opencollabui.ui.theme.OpenCollabUITheme

import com.example.opencollabui.viewmodel.ExploreViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OpenCollabUITheme {
                // 1. Initialize the ViewModel
                // This creates the 'Brain' of our screen
                val viewModel: ExploreViewModel = viewModel()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // 2. Launch your actual ExploreScreen
                    // We pass the innerPadding so the UI doesn't overlap with the status bar
                    ExploreScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}