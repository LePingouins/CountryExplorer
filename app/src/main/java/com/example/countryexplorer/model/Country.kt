package com.example.countryexplorer.model

data class Country(
    val country: String,
    val capital: String,
    val abbreviation: String,
    val officialLanguage: String,
    val population: String,
    val gdp: String?,
    val currencyCode: String?,
    val lifeExpectancy: String?,
    val callingCode: String?
)