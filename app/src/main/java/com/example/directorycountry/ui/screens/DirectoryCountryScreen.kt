package com.example.directorycountry.ui.screens

import android.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.directorycountry.Country
import com.example.directorycountry.countryFilter
import kotlin.math.exp

@Composable
fun StartScreen(
    onCountryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var textSearch by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf<String?>(null) }
    var selectedCurrency by remember { mutableStateOf<String?>(null) }

    // Список стран с регионом и валютой
    val allCountries = remember {
        listOf(
            Country("ru", "Россия", "Europe", "RUB"),
            Country("ua", "Украина", "Europe", "UAH"),
            Country("ee", "Эстония", "Europe", "EUR"),
            Country("cn", "Китай", "Asia", "CNY"),
            Country("hu", "Венгрия", "Europe", "HUF"),
            Country("kz", "Казахстан", "Asia", "KZT"),
            Country("uz", "Узбекистан", "Asia", "UZS"),
            Country("kg", "Кыргызстан", "Asia", "KGS")
        )
    }

    // Уникальные значения для выпадающих списков
    val regions = remember { allCountries.map { it.region }.distinct().sorted() }
    val currencies = remember { allCountries.map { it.currency }.distinct().sorted() }

    // Фильтр по строке поиска
    val displayedCountries = countryFilter(
        allCountries = allCountries,
        selectedRegion = selectedRegion,
        selectedCurrency = selectedCurrency
    )
        .filter { it.name.contains(textSearch, ignoreCase = true) }
        .sortedBy { it.name }

    Column(Modifier.fillMaxSize()) {
        Text(
            text = "Справочник стран",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp)
        )

        OutlinedTextField(
            value = textSearch,
            onValueChange = { textSearch = it },
            label = { Text("Поиск стран") },
            placeholder = { Text("Введите название страны") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color.Black,
                disabledBorderColor = Color.Black,
                focusedLabelColor = Color.Black,
                unfocusedLabelColor = Color.Black,
                cursorColor = Color.Black
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .padding(bottom = 10.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterDropdown(
                label = "Регион",
                options = regions,
                selected = selectedRegion,
                onSelected = { selectedRegion = it },
                modifier = Modifier.weight(1f)
            )
            FilterDropdown(
                label = "Валюта",
                options = currencies,
                selected = selectedCurrency,
                onSelected = { selectedCurrency = it },
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider(
            modifier = Modifier
                .padding(vertical = 10.dp, horizontal = 12.dp),
            thickness = 3.dp,
            color = Color.Black
        )

        LazyColumn(
            Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(displayedCountries, key = { it.id }) { country ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(75.dp)
                        .padding(horizontal = 12.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color = Color(0xFFced5d9))
                        .clickable { onCountryClick(country.id) },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier
                                .size(40.dp)
                        )
                        Spacer(Modifier.width(16.dp))
                        Text(
                            country.name,
                            fontSize = 30.sp,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterDropdown(
    label: String,
    options: List<String>,
    selected: String?,
    onSelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.FilterList, // иконка фильтра слева
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
                Text(
                    text = selected ?: label,
                    color = Color.Black,
                    fontSize = 14.sp,
                    maxLines = 1
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color.Black
                )
            }
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = Color.White
        ) {
            DropdownMenuItem(
                text = { Text("Все") },
                onClick = {
                    onSelected(null)
                    expanded = false
                }
            )

            HorizontalDivider(
                modifier = Modifier
                    .padding(horizontal = 10.dp),
                color = Color.Black,
                thickness = 3.dp
            )

            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DirectoryCountryScreen() {
    StartScreen(onCountryClick = {})
}