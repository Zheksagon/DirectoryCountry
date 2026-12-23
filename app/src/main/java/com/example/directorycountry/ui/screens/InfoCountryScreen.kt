package com.example.directorycountry.ui.screens

import android.R
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.directorycountry.data.*
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(
    country: Country?,
    bordersText: String,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    val wikiUrl = country?.links?.wikipedia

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
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFB8CCD6), // цвет фона TopAppBar
                    titleContentColor = Color.Black,
                    navigationIconContentColor = Color.Black
                )
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFCFDDE4))
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()), // прокрутка всего содержимого
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = country?.flag?.urlPng,
                contentDescription = null,
                modifier = Modifier
                    .width(200.dp)
                    .height(150.dp)
                    .padding(15.dp)
            )

            InfoRow(
                text = "Официальное название: ${country?.displayOfficialName ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "Столица: ${country?.capitals?.joinToString(", ") { it.name }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "Регион: ${
                    if (!country?.subregion.isNullOrBlank()) "${country?.region} (${country?.subregion})"
                    else country?.region ?: "Нет данных"
                }"
            )
            InfoDivider()
            InfoRow(
                text = "Население: ${country?.population?.let { "%,d".format(it).replace(',', ' ') } ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "С кем граничит: $bordersText"
            )
            InfoDivider()
            InfoRow(
                text = "Площадь (в км²): ${country?.area?.kilometers?.let { "%,.0f".format(it).replace(',', ' ') } ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "Государственные языки: ${country?.languages?.joinToString(", ") { it.name }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "Валюта: ${country?.currencies?.joinToString(", ") { "${it.name} (${it.code}, ${it.symbol})" }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "Телефонный код: ${country?.callingCodes?.joinToString(", ") { "+$it" }?.ifEmpty { "Нет данных" } ?: "Нет данных"}"
            )
            InfoDivider()
            InfoRow(
                text = "Форма правления: ${country?.governmentType?.ifBlank { "Нет данных" } ?: "Нет данных"}"
            )

            if (!wikiUrl.isNullOrBlank()) {
                OutlinedButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(wikiUrl))
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(12.dp), // форма скругления
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.Black, // цвет фона, повторяет форму
                        contentColor = Color.Black           // цвет текста
                    ),
                    border = BorderStroke(1.dp, Color.Black) // цвет и толщина границы
                ) {
                    Text(
                        text = "Узнать больше",
                        fontSize = 24.sp,
                        color = Color.White,
                        modifier = Modifier
                            .padding(vertical = 10.dp)
                        )
                }
            }
        }
    }
}

@Composable
private fun InfoRow(text: String) {
    Text(
        text = text,
        fontSize = 18.sp,
        modifier = Modifier
            .background(Color(0xFFDCE6EB))
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 12.dp)
    )
}

@Composable
private fun InfoDivider() {
    HorizontalDivider(
        thickness = 1.5.dp,
        color = Color.Gray,
        modifier = Modifier
            .background(Color(0xFFDCE6EB))
            .padding(horizontal = 8.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun InfoCountryScreen() {
    val hungary = Country(
        uuid = "7f3b8c12-1a2b-4c3d-8e9f-000000000005",
        names = Names(
            common = "Hungary",
            official = "Hungary",
            translations = Translations(
                rus = RusName(common = "Венгрия", official = "Венгрия")
            )
        ),
        codes = Codes(alpha3 = "HUN"),
        flag = FlagCountry(urlPng = "https://restcountries.com"),
        capitals = listOf(CapitalCountry("Будапешт")),
        region = "Europe",
        subregion = "Central Europe",
        borders = listOf("AUT", "HRV", "ROU", "SRB", "SVK", "SVN", "UKR"),
        callingCodes = listOf("36"),
        currencies = listOf(CurrencyCountry("HUF", "Венгерский форинт", "Ft")),
        governmentType = "Унитарная парламентская республика",
        links = CountryLinks("https://wikipedia.org"),
        population = 9600000,
        area = Kilometers(93028.0),
        languages = listOf(LanguagesCountry("Венгерский", "hu"))
    )

    InfoScreen(
        country = hungary,
        bordersText = "Австрия, Хорватия, Румыния, Сербия, Словакия, Словения, Украина",
        onBackClick = {}
    )
}