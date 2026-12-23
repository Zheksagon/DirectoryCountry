package com.example.directorycountry.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountryAll(
    val data: CountryData
)

@Serializable
data class CountryData(
    val objects: List<Country>
)

@Serializable
data class Country(
    val uuid: String,
    val names: Names,
    val codes: Codes? = null,
    val flag: FlagCountry,
    val capitals: List<CapitalCountry> = emptyList(),
    val region: String,
    val subregion: String = "",
    val borders: List<String> = emptyList(),
    @SerialName("calling_codes") val callingCodes: List<String> = emptyList(),
    val currencies: List<CurrencyCountry> = emptyList(),
    @SerialName("government_type") val governmentType: String = "",
    val links: CountryLinks? = null,
    val population: Long,
    val area: Kilometers,
    val languages: List<LanguagesCountry> = emptyList()
) {
    // Основное название на русском сразу из translations.rus (с запасом на common)
    val displayName: String
        get() = names.translations?.rus?.common
            ?: names.common
            ?: "Без названия"

    // Официальное название на русском сразу из translations.rus (с запасом на official)
    val displayOfficialName: String
        get() = names.translations?.rus?.official
            ?: names.official
            ?: displayName
}

@Serializable
data class Names(
    val common: String? = null,
    val official: String? = null,
    val translations: Translations? = null
)

@Serializable
data class Translations(
    val rus: RusName? = null
)

@Serializable
data class RusName(
    val common: String,
    val official: String
)

@Serializable
data class Codes(
    @SerialName("alpha_3") val alpha3: String
)

@Serializable
data class FlagCountry(
    @SerialName("url_png") val urlPng: String
)

@Serializable
data class CapitalCountry(
    val name: String
)

@Serializable
data class CurrencyCountry(
    val code: String,
    val name: String,
    val symbol: String
)

@Serializable
data class CountryLinks(
    val wikipedia: String? = null
)

@Serializable
data class Kilometers(
    val kilometers: Double
)

@Serializable
data class LanguagesCountry(
    val name: String,
    val bcp47: String
)
