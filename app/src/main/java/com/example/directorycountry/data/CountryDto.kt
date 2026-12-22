package com.example.directorycountry.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountryAll(val data: CountryData)

@Serializable
data class CountryData(val objects: List<Country>)

@Serializable
data class Country(
    val uuid: String,
    val names: Names,
    val flag: FlagCountry,
    val region: String,
    val currencies: List<CurrencyCountry> = emptyList(),
    val population: Long,
    val area: Kilometers,
    val languages: List<LanguagesCountry> = emptyList()
)

@Serializable
data class Names(
    val native: Native
)

@Serializable
data class Native(
    val rus: RusName
)

@Serializable
data class RusName(
    val common: String,
    val official: String
)

@Serializable
data class FlagCountry(
    @SerialName("url_png") val urlPng: String
)

@Serializable
data class CurrencyCountry(
    val code: String,
    val name: String,
    val symbol: String
)

@Serializable
data class Kilometers(val kilometers: Double)

@Serializable
data class LanguagesCountry(
    val name: String,
    val bcp47: String
)
