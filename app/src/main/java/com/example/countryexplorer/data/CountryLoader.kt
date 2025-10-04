package com.example.countryexplorer.data

import android.content.Context
import com.example.countryexplorer.model.Country
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun loadCountries(context: Context): List<Country> {
    val json = context.assets.open("countries.json").bufferedReader().use { it.readText() }
    val type = object : TypeToken<List<Country>>() {}.type
    return Gson().fromJson(json, type)
}
