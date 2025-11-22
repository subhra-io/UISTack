package com.example.chunksidea.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.chunksidea.navigation.Routes

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("UI Chunks", style = MaterialTheme.typography.titleLarge)

        Button(
            onClick = { navController.navigate(Routes.GLASS) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Glass UI Card")
        }

        Button(
            onClick = { navController.navigate(Routes.POSTS) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("LinkedIn Style Posts")
        }

        Button(
            onClick = { navController.navigate(Routes.MAP) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Map Preview UI")
        }
    }
}
