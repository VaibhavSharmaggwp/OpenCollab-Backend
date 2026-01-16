package com.example.opencollabui.uii

import androidx.compose.animation.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.opencollabui.data.GithubIssue

@Composable
fun IssueItem(issue: GithubIssue){
    val uriHandler = LocalUriHandler.current // the "Hands" that open the browser
    var visible by remember { mutableStateOf(false) }

    // Simple entry animation trigger
    LaunchedEffect(Unit) {visible = true }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandVertically()
    ){
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clickable{uriHandler.openUri(issue.html_url)}, // Open github
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
            shape = MaterialTheme.shapes.large
        ){
            Column(modifier = Modifier.padding(20.dp)){
                Text(
                    text = issue.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold

                )

                Spacer(modifier = Modifier.height(8.dp))

                // Status Badge
                Surface(
                    color = if(issue.state == "open") Color(0xFF2ECC71) else Color.LightGray,
                    shape = MaterialTheme.shapes.small
                ){
                    Text(
                        text = issue.state.uppercase(),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White

                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = issue.body?.take(120)?.plus("...") ?: "No description provided",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun PreviewIssueItem() {
    MaterialTheme {
        IssueItem(
            issue = GithubIssue(
                id = 1,
                title = "Fix: Memory leak in Navigation",
                html_url = "",
                state = "open",
                body = "We found a memory leak when rotating the screen...",
                labels = emptyList()
            )
        )
    }
}