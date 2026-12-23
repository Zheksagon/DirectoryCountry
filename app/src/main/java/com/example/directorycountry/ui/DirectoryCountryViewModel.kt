package com.example.directorycountry.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.directorycountry.data.FavoriteManager
import com.example.directorycountry.data.Country
import com.example.directorycountry.data.CountryRepository
import kotlinx.coroutines.launch

class DirectoryCountryViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CountryRepository()

    // Список стран теперь изменяемый state, так как приходит из сети не мгновенно
    var allCountries by mutableStateOf<List<Country>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var textSearch by mutableStateOf("")
        private set

    var selectedRegion by mutableStateOf<String?>(null)
        private set

    var selectedCurrency by mutableStateOf<String?>(null)
        private set

    var showFavoritesOnly by mutableStateOf(false)
        private set

    var favoriteIds by mutableStateOf<Set<String>>(FavoriteManager.getFavoriteIds(application).toSet())
        private set

    init {
        loadCountries()
    }

    fun loadCountries() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                allCountries = repository.getCountries()
            } catch (e: Exception) {
                errorMessage = "Ошибка загрузки: ${e.localizedMessage ?: "Проверьте интернет"}"
            } finally {
                isLoading = false
            }
        }
    }

    val regions: List<String>
        get() = allCountries.map { it.region }.distinct().sorted()

    val currencies: List<String>
        get() = allCountries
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
                country.displayName
            }

    fun getBordersText(borderCodes: List<String>): String {
        if (borderCodes.isEmpty()) return "Нет сухопутных границ"
        val codeToName = allCountries.associate { country ->
            (country.codes?.alpha3 ?: "") to country.displayName
        }
        return borderCodes.joinToString(", ") { code ->
            codeToName[code] ?: code
        }
    }

    fun onSearchChange(newQuery: String) { textSearch = newQuery }
    fun onRegionSelected(region: String?) { selectedRegion = region }
    fun onCurrencySelected(currency: String?) { selectedCurrency = currency }
    fun onToggleFavoritesOnly() { showFavoritesOnly = !showFavoritesOnly }

    fun onToggleCountryFavorite(countryUuid: String) {
        val nowFavorite = FavoriteManager.toggleFavorite(getApplication(), countryUuid)
        favoriteIds = if (nowFavorite) favoriteIds + countryUuid else favoriteIds - countryUuid
    }

    private fun countryFilter(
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
