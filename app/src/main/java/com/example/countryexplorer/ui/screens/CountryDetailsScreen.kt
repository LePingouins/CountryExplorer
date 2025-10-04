package com.example.countryexplorer.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.countryexplorer.data.loadCountries

@Composable
fun CountryDetailsScreen(navController: NavController, countryName: String) {
    val context = LocalContext.current
    val country = loadCountries(context).find { it.country == countryName }

    country?.let {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            val flagUrl = "https://flagcdn.com/w320/${it.abbreviation.lowercase()}.png"

            Image(
                painter = rememberAsyncImagePainter(flagUrl),
                contentDescription = "Flag",
                modifier = Modifier.fillMaxWidth().height(200.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("GDP: ${it.gdp ?: "N/A"}")
            Text("Currency: ${it.currencyCode ?: "N/A"}")
            Text("Life Expectancy: ${it.lifeExpectancy ?: "N/A"}")
            Text("Calling Code: +${it.callingCode ?: "N/A"}")

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text("Back")
            }
        }
    }
}