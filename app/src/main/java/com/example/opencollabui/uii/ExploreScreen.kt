package com.example.opencollabui.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.*
import com.example.opencollabui.uii.IssueItem
import com.example.opencollabui.viewmodel.ExploreViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    viewModel: ExploreViewModel,
    modifier: Modifier = Modifier
) {
    // 1. Observe data and errors from the ViewModel
    val issues by viewModel.issues.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    // 2. Lottie Setup
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(com.example.opencollabui.R.raw.loading)
    )
    val progress by animateLottieCompositionAsState(
        composition,
        iterations = LottieConstants.IterateForever
    )

    Scaffold(
        modifier = modifier,
        topBar = {
            LargeTopAppBar(
                title = { Text("Explore Issues", fontWeight = FontWeight.Black) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.fetchIssues() }) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = "Refresh")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            // Priority 1: Show Error Message if one exists
            if (errorMessage != null) {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Oops! Something went wrong",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = errorMessage!!,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Red,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = { viewModel.fetchIssues() }) {
                        Text("Try Again")
                    }
                }
            }
            // Priority 2: Show Lottie if loading (no issues yet)
            else if (issues.isEmpty()) {
                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier
                        .size(250.dp)
                        .align(Alignment.Center)
                )
            }
            // Priority 3: Show the list of data
            else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(issues) { issue ->
                        IssueItem(issue = issue)
                    }
                }
            }
        }
    }
}