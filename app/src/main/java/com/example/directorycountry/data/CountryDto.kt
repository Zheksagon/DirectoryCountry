package com.example.directorycountry.data

import kotlinx.serialization.Serializable

@Serializable
data class CountryAll(val data: CountryData)

@Serializable
data class CountryData(val objects: List<Country>)

@Serializable
data class Country(
    val names: Common,
    val population: Long,
    val area: Kilometers,
    val languages: List<LanguagesCountry> = emptyList()
)

@Serializable
data class Common(val common: String)

@Serializable
data class Kilometers(val kilometers: Double)

@Serializable
data class LanguagesCountry(
    val name: String,
    val bcp47: String
)



