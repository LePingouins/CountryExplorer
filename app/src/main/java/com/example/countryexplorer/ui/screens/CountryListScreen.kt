package com.example.countryexplorer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.countryexplorer.data.loadCountries
import com.example.countryexplorer.data.loadFavorites
import com.example.countryexplorer.data.saveFavorites
import com.example.countryexplorer.model.Country
import com.example.countryexplorer.ui.components.CountryCard

@Composable
fun CountryListScreen(navController: NavController) {
    val context = LocalContext.current
    var search by remember { mutableStateOf("") }
    val allCountries = remember { loadCountries(context) }
    var favorites by remember {
        mutableStateOf(loadFavorites(context).map { it.country }.toSet())
    }


    val filtered = allCountries.filter {
        it.country.contains(search, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                label = { Text("Search Countries") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                val favList = allCountries.filter { favorites.contains(it.country) }
                saveFavorites(context, favList)
                navController.navigate("favorites")
            }) {
                Text("See Favorites")
            }
        }

        LazyColumn {
            items(filtered.size) { index ->
                val country = filtered[index]
                CountryCard(
                    country = country,
                    isFavorite = favorites.contains(country.country),
                    onToggleFavorite = {
                        favorites = if (favorites.contains(country.country))
                            favorites - country.country
                        else
                            favorites + country.country
                    },
                    onClick = {
                        navController.navigate("details/${country.country}")
                    }
                )
            }
        }
    }
}