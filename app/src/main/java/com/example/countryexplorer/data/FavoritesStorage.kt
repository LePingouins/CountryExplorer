package com.example.countryexplorer.data

import android.content.Context
import com.example.countryexplorer.model.Country
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun saveFavorites(context: Context, favorites: List<Country>) {
    val json = Gson().toJson(favorites)
    context.openFileOutput("favorites.json", Context.MODE_PRIVATE).use {
        it.write(json.toByteArray())
    }
}

fun loadFavorites(context: Context): List<Country> {
    return try {
        val json = context.openFileInput("favorites.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<Country>>() {}.type
        Gson().fromJson(json, type)
    } catch (e: Exception) {
        emptyList()
    }
}