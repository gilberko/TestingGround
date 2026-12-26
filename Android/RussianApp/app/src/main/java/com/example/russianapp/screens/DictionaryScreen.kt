package com.example.russianapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.russianapp.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(
    onBack: () -> Unit,
    onVerbs: () -> Unit,
    onColors: () -> Unit,
    onNumbers: () -> Unit,
    onMovement: () -> Unit,
    onAdjectives: () -> Unit,
    onAdverbs: () -> Unit,
    onFood: () -> Unit,
    onPlaces: () -> Unit,
    onPeopleAnimals: () -> Unit,
    onWork: () -> Unit,
    onHouse: () -> Unit,
    onQuantifiers: () -> Unit,
    onClothes: () -> Unit,
    onVacation: () -> Unit,
    onCooking: () -> Unit,
    onOfficeSchool: () -> Unit,
    onCountries: () -> Unit,
    onBasicWords: () -> Unit,
    onWeekdaysMonths: () -> Unit,
    onTimeExpressions: () -> Unit,
    onMindPsychology: () -> Unit,
    onBodyHealth: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.russian_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {},
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                val buttons = listOf(
                    "Verbs"            to onVerbs,
                    "Colors"           to onColors,
                    "Numbers"          to onNumbers,
                    "Movement"         to onMovement,
                    "Adjectives"       to onAdjectives,
                    "Adverbs"          to onAdverbs,
                    "Food"             to onFood,
                    "Places"           to onPlaces,
                    "People & Animals" to onPeopleAnimals,
                    "Work & Jobs"      to onWork,
                    "House, Home and Real Estate" to onHouse,
                    "Many, Few, A Lot, All, Whole" to onQuantifiers,
                    "Clothes"          to onClothes,
                    "Vacation"         to onVacation,
                    "Cooking"          to onCooking,
                    "Office & School"  to onOfficeSchool,
                    "Countries, Nationalities & Languages" to onCountries,
                    "Basic Words, Expressions\n& Greetings" to onBasicWords,
                    "Weekdays and Months" to onWeekdaysMonths,
                    "Time Related Expressions" to onTimeExpressions,
                    "Mind and Psychology" to onMindPsychology,
                    "Body and Health"  to onBodyHealth
                )
                itemsIndexed(buttons.chunked(2)) { rowIndex, pair ->
                    if (rowIndex > 0) Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { (label, action) ->
                            OutlinedButton(
                                onClick = action,
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color.Black,
                                    contentColor = Color.White
                                )
                            ) {
                                Text(label)
                            }
                        }
                        if (pair.size < 2) Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
