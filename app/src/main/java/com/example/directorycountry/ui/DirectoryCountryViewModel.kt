package com.example.directorycountry.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.directorycountry.FavoriteManager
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
                country.names.native.rus.common.contains(textSearch, ignoreCase = true)
            }
            .filter { country ->
                !showFavoritesOnly || country.uuid in favoriteIds
            }
            .sortedBy { country ->
                country.names.native.rus.common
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
}
