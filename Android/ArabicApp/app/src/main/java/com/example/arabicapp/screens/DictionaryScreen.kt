package com.example.arabicapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DictionaryScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(32.dp)
    ) {
        Button(
            onClick = { navController.navigate("dict_first_words") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) { Text("First Words") }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("numbers") },
                modifier = Modifier.weight(1f)
            ) { Text("The Numbers") }
            Button(
                onClick = { navController.navigate("common_words") },
                modifier = Modifier.weight(1f)
            ) { Text("Common Words") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("common_verbs") },
                modifier = Modifier.weight(1f)
            ) { Text("Common Verbs") }
            Button(
                onClick = { navController.navigate("common_adjectives") },
                modifier = Modifier.weight(1f)
            ) { Text("Common Adjectives") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("common_adverbs") },
                modifier = Modifier.weight(1f)
            ) { Text("Common Adverbs") }
            Button(
                onClick = { navController.navigate("colors") },
                modifier = Modifier.weight(1f)
            ) { Text("Colors") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("greetings") },
                modifier = Modifier.weight(1f)
            ) { Text("Politeness and Greetings") }
            Button(
                onClick = { navController.navigate("dict_small_talk") },
                modifier = Modifier.weight(1f)
            ) { Text("Small Talk") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_common_expressions") },
                modifier = Modifier.weight(1f)
            ) { Text("Common Expressions") }
            Button(
                onClick = { navController.navigate("foods_eating") },
                modifier = Modifier.weight(1f)
            ) { Text("Foods and Eating") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("time_words") },
                modifier = Modifier.weight(1f)
            ) { Text("Time") }
            Button(
                onClick = { navController.navigate("location_movement") },
                modifier = Modifier.weight(1f)
            ) { Text("Location and Movement") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("jobs_occupations") },
                modifier = Modifier.weight(1f)
            ) { Text("Jobs and Occupations") }
            Button(
                onClick = { navController.navigate("city_nature") },
                modifier = Modifier.weight(1f)
            ) { Text("City and Nature") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("transportation") },
                modifier = Modifier.weight(1f)
            ) { Text("Transportation") }
            Button(
                onClick = { navController.navigate("simple_conj_verbs") },
                modifier = Modifier.weight(1f)
            ) { Text("Simple Conjugated Verbs") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_prepositions_connecting") },
                modifier = Modifier.weight(1f)
            ) { Text("Prepositions and Connecting Words") }
            Button(
                onClick = { navController.navigate("dict_places_events") },
                modifier = Modifier.weight(1f)
            ) { Text("Places and Events") }
        }
            Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_clothes") },
                modifier = Modifier.weight(1f)
            ) { Text("Clothes") }
            Button(
                onClick = { navController.navigate("dict_body") },
                modifier = Modifier.weight(1f)
            ) { Text("Body") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_medical") },
                modifier = Modifier.weight(1f)
            ) { Text("Medical") }
            Button(
                onClick = { navController.navigate("dict_money") },
                modifier = Modifier.weight(1f)
            ) { Text("Money") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_hobbies") },
                modifier = Modifier.weight(1f)
            ) { Text("Sport and Hobbies") }
            Button(
                onClick = { navController.navigate("dict_government_army") },
                modifier = Modifier.weight(1f)
            ) { Text("Government and Army") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_arts_media") },
                modifier = Modifier.weight(1f)
            ) { Text("Arts and Media") }
            Button(
                onClick = { navController.navigate("dict_math_engineering") },
                modifier = Modifier.weight(1f)
            ) { Text("Math and Engineering") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_tourism_travel") },
                modifier = Modifier.weight(1f)
            ) { Text("Tourism and Traveling") }
            Button(
                onClick = { navController.navigate("dict_weather") },
                modifier = Modifier.weight(1f)
            ) { Text("The Weather") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_real_estate") },
                modifier = Modifier.weight(1f)
            ) { Text("Homes, Apartments and Real Estate") }
            Button(
                onClick = { navController.navigate("dict_work_office") },
                modifier = Modifier.weight(1f)
            ) { Text("Work and Office") }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { navController.navigate("dict_psychology") },
                modifier = Modifier.weight(1f)
            ) { Text("Psychology") }
            Button(
                onClick = { navController.navigate("dict_need_must") },
                modifier = Modifier.weight(1f)
            ) { Text("Need, Must, Ask, Have…") }
        }
        Button(
            onClick = { navController.navigate("dict_animals") },
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) { Text("Animals") }
    }
}
