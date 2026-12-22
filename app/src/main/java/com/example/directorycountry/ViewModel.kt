package com.example.directorycountry

data class Country(
    val id: String,
    val name: String,
    val region: String,
    val currency: String
)

// ФИЛЬТР
fun countryFilter(
    allCountries: List<Country>,
    selectedRegion: String?,
    selectedCurrency: String?
): List<Country> {
    return allCountries.filter { country ->
        (selectedRegion == null || country.region == selectedRegion) &&
        (selectedCurrency == null || country.currency == selectedCurrency)
    }
}