package com.example.countryexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.countryexplorer.data.loadFavorites
import com.example.countryexplorer.data.saveFavorites
import com.example.countryexplorer.model.Country
import com.example.countryexplorer.ui.components.CountryCard

@Composable
fun FavoritesScreen(navController: NavController) {
    val context = LocalContext.current
    var favorites = remember { mutableStateListOf(*loadFavorites(context).toTypedArray()) }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Text("Favorites", style = MaterialTheme.typography.headlineMedium)
        LazyColumn {
            items(favorites.size) { index ->
                val country = favorites[index]
                CountryCard(
                    country = country,
                    isFavorite = true,
                    onToggleFavorite = {
                        favorites.remove(country)
                        saveFavorites(context, favorites)
                    },
                    onClick = {
                        navController.navigate("details/${country.country}")
                    }
                )
            }
        }
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(top = 16.dp)) {
            Text("Back")
        }
    }
}
