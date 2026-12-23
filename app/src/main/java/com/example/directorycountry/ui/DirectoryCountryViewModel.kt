package com.example.directorycountry.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.directorycountry.data.FavoriteManager
import com.example.directorycountry.data.Country
import com.example.directorycountry.data.CountryRepository

class DirectoryCountryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CountryRepository(application)

    val allCountries: List<Country> = repository.getCountries()

    var textSearch by mutableStateOf("")
        private set

    var selectedRegion by mutableStateOf<String?>(null)
        private set

    var selectedCurrency by mutableStateOf<String?>(null)
        private set

    // Новые состояния для избранного
    var showFavoritesOnly by mutableStateOf(false)
        private set

    var favoriteIds by mutableStateOf<Set<String>>(FavoriteManager.getFavoriteIds(application).toSet())
        private set

    var selectedCountry by mutableStateOf<Country?>(null)
        private set

    val regions: List<String> = allCountries.map { it.region }.distinct().sorted()
    val currencies: List<String> = allCountries
        .flatMap { country -> country.currencies.map { it.code } }
        .distinct()
        .sorted()

    val displayedCountries: List<Country>
        get() = countryFilter(
            allCountries = allCountries,
            selectedRegion = selectedRegion,
            selectedCurrency = selectedCurrency
        )
            .filter { country ->
                country.displayName.contains(textSearch, ignoreCase = true)
            }
            .filter { country ->
                !showFavoritesOnly || country.uuid in favoriteIds
            }
            .sortedBy { country ->
                country.names.translations?.rus?.common
            }

    fun onSearchChange(newQuery: String) {
        textSearch = newQuery
    }

    fun onRegionSelected(region: String?) {
        selectedRegion = region
    }

    fun onCurrencySelected(currency: String?) {
        selectedCurrency = currency
    }

    fun onToggleFavoritesOnly() {
        showFavoritesOnly = !showFavoritesOnly
    }

    fun onToggleCountryFavorite(countryUuid: String) {
        val nowFavorite = FavoriteManager.toggleFavorite(getApplication(), countryUuid)
        favoriteIds = if (nowFavorite) {
            favoriteIds + countryUuid
        } else {
            favoriteIds - countryUuid
        }
    }

    fun selectCountryByUuid(uuid: String) {
        selectedCountry = allCountries.find { it.uuid == uuid }
    }

    fun countryFilter(
        allCountries: List<Country>,
        selectedRegion: String?,
        selectedCurrency: String?
    ): List<Country> {
        return allCountries.filter { country ->
            (selectedRegion == null || country.region == selectedRegion) &&
                    (selectedCurrency == null || country.currencies.any { it.code == selectedCurrency })
        }
    }

    fun getBordersText(borders: List<String>): String {
        if (borders.isEmpty()) return "Нет сухопутных границ"

        val codeMap = allCountries.associate { country ->
            (country.codes?.alpha3 ?: "") to country.displayName
        }
        return borders.joinToString(", ") { code ->
            codeMap[code] ?: code
        }
    }

}
