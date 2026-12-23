package com.example.directorycountry.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.directorycountry.data.Country
import com.example.directorycountry.data.CountryRepository
import android.net.Uri


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(
    country: Country?,
    bordersText: String,
    onBackClick: () -> Unit
    ) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = country?.names?.translations?.rus?.common ?: "О стране")
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(
                text = "Официальное название: ${country?.displayOfficialName ?: "Нет данных"}"
            )

            Text(
                text = "Столица: ${country?.capitals?.joinToString(", ") { it.name }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )

            Text(
                text = "Регион: ${
                    if (!country?.subregion.isNullOrBlank()) "${country?.region} (${country?.subregion})"
                    else country?.region ?: "Нет данных"
                }"
            )

            Text(
                text = "Население: ${country?.population?.let { "%,d".format(it).replace(',', ' ') } ?: "Нет данных"}"
            )

            Text(
                text = "С кем граничит: $bordersText"
            )

            Text(
                text = "Площадь (в км²): ${country?.area?.kilometers?.let { "%,.0f".format(it).replace(',', ' ') } ?: "Нет данных"}"
            )

            Text(
                text = "Государственные языки: ${country?.languages?.joinToString(", ") { it.name }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )

            Text(
                text = "Валюта: ${country?.currencies?.joinToString(", ") { "${it.name} (${it.code}, ${it.symbol})" }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )

            Text(
                text = "Телефонный код: ${country?.callingCodes?.joinToString(", ") { "+$it" }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )

            Text(
                text = "Форма правления: ${country?.governmentType?.ifBlank { "Нет данных" } ?: "Нет данных"}"
            )

            val context = LocalContext.current
            val wikiUrl = country?.links?.wikipedia
            if (!wikiUrl.isNullOrBlank()) {
                OutlinedButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(wikiUrl))
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Узнать больше")
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun InfoCountryScreen() {
    val context = LocalContext.current

    val hungary = remember {
        CountryRepository(context)
            .getCountries()
            .find { it.uuid == "7f3b8c12-1a2b-4c3d-8e9f-000000000005" }
    }

    InfoScreen(
        country = hungary,
        bordersText = "Австрия, Хорватия, Румыния, Украина",
        onBackClick = {}
    )
}