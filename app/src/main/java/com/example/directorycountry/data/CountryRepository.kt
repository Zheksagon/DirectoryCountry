package com.example.directorycountry.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class CountryRepository {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.restcountries.com/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    private val apiService: CountriesApiService = retrofit.create(CountriesApiService::class.java)

    suspend fun getCountries(): List<Country> {
        val allCountries = mutableListOf<Country>()
        val pageSize = 50
        var currentOffset = 0

        while (true) {
            val page = apiService.getCountriesPage(
                limit = pageSize,
                offset = currentOffset
            ).data.objects

            allCountries.addAll(page)

            if (page.size < pageSize) {
                break
            }

            currentOffset += pageSize
        }

        return allCountries
    }

}
