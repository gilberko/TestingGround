package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DialoguesScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 32.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("market_meeting") },
                modifier = Modifier.weight(1f)
            ) { Text("Meeting in the Market") }
            Button(
                onClick = { navController.navigate("restaurant_dialogue") },
                modifier = Modifier.weight(1f)
            ) { Text("At the Restaurant") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("directions_dialogue") },
                modifier = Modifier.weight(1f)
            ) { Text("Asking For Directions") }
            Button(
                onClick = { navController.navigate("tech_interview_dialogue") },
                modifier = Modifier.weight(1f)
            ) { Text("Tech Interview") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("first_date_dialogue") },
                modifier = Modifier.weight(1f)
            ) { Text("First Date") }
            Button(
                onClick = { navController.navigate("train_station_dialogue") },
                modifier = Modifier.weight(1f)
            ) { Text("Train Station") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("news_reporter_dialogue") },
                modifier = Modifier.weight(1f)
            ) { Text("News Reporter") }
        }
    }
}
