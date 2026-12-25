package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ExamplesScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { navController.navigate("reading_examples") }, modifier = Modifier.weight(1f)) { Text("Examples Of Reading In Arabic") }
            Button(onClick = { navController.navigate("examples_directions") }, modifier = Modifier.weight(1f)) { Text("Directions") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { navController.navigate("examples_prepositions") }, modifier = Modifier.weight(1f)) { Text("Prepositions") }
            Button(onClick = { navController.navigate("examples_verb_tenses") }, modifier = Modifier.weight(1f)) { Text("Verb Conjugation In Different Tenses") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { navController.navigate("examples_comparisons") }, modifier = Modifier.weight(1f)) { Text("Comparisons") }
            Button(onClick = { navController.navigate("examples_elaborate_verbs") }, modifier = Modifier.weight(1f)) { Text("More Elaborate Verb Examples") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { navController.navigate("examples_sing_dual_pl") }, modifier = Modifier.weight(1f)) { Text("Singular, Dual and Plural") }
            Button(onClick = { navController.navigate("examples_verbs_prepositions") }, modifier = Modifier.weight(1f)) { Text("Verbs and Prepositions") }
        }
    }
}
