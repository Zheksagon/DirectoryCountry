package com.example.directorycountry.data

import android.content.Context
import com.example.directorycountry.R
import kotlinx.serialization.json.Json

class CountryRepository(private val context: Context) {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    fun getCountries(): List<Country> {
        val jsonString = context.resources
            .openRawResource(R.raw.countries)
            .bufferedReader()
            .use { it.readText() }

        val parsedData = json.decodeFromString<CountryAll>(jsonString)
        return parsedData.data.objects
    }
}
