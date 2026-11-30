package com.example.italytravel.screens

import androidx.compose.runtime.Composable

@Composable
fun RomeScreen(
    onBack: () -> Unit,
    onOpenNature: () -> Unit,
    onOpenParks: () -> Unit,
    onOpenFoodRelated: () -> Unit,
    onOpenShopping: () -> Unit,
    onOpenShoppingCenters: () -> Unit,
    onOpenSupermarkets: () -> Unit,
    onOpenOpticStores: () -> Unit,
    onOpenAttractions: () -> Unit,
    onOpenGeneralInfo: () -> Unit,
    onOpenTransport: () -> Unit
) {
    MenuScreen(
        title = "Rome",
        onBack = onBack,
        items = listOf(
            "Nature And Day Trips" to onOpenNature,
            "Parks and Playgrounds" to onOpenParks,
            "Food Related" to onOpenFoodRelated,
            "Shopping" to onOpenShopping,
            "Shopping Centers" to onOpenShoppingCenters,
            "Supermarkets" to onOpenSupermarkets,
            "Optic Stores" to onOpenOpticStores,
            "Attractions" to onOpenAttractions,
            "Public Transportation" to onOpenTransport,
            "General Information" to onOpenGeneralInfo
        )
    )
}

/** Rome -> Food Related: selection screen for all food topics. */
@Composable
fun RomeFoodRelatedScreen(
    onBack: () -> Unit,
    onOpenCoffee: () -> Unit,
    onOpenFood: () -> Unit,
    onOpenFornoPizza: () -> Unit,
    onOpenKoreanFood: () -> Unit,
    onOpenIceCream: () -> Unit,
    onOpenGlutenFree: () -> Unit,
    onOpenFastFood: () -> Unit
) {
    MenuScreen(
        title = "Rome - Food Related",
        onBack = onBack,
        items = listOf(
            "Coffee" to onOpenCoffee,
            "Local Food" to onOpenFood,
            "Forno and Rome Pizza (cut to size)" to onOpenFornoPizza,
            "Korean Food" to onOpenKoreanFood,
            "Ice Cream" to onOpenIceCream,
            "Gluten Free" to onOpenGlutenFree,
            "Fast Food Chains" to onOpenFastFood
        )
    )
}
