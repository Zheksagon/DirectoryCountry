package com.example.directorycountry.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.directorycountry.data.Country
import kotlin.String
import kotlin.collections.List
import com.example.directorycountry.R

@Composable
fun StartScreen(
    displayedCountries: List<Country>,
    regions: List<String>,
    currencies: List<String>,
    favoriteIds: Set<String>,
    textSearch: String,
    selectedRegion: String?,
    selectedCurrency: String?,
    showFavoritesOnly: Boolean,
    onSearchChange: (String) -> Unit,
    onRegionSelected: (String?) -> Unit,
    onCurrencySelected: (String?) -> Unit,
    onToggleFavoritesOnly: () -> Unit,
    onToggleCountryFavorite: (String) -> Unit,
    onCountryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFFD6E4EA))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFB8CCD6)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.icon_for_app),
                contentDescription = "Лого приложения",
                modifier = Modifier.size(150.dp),
                alpha = 0.55f
            )

            Text(
                text = "Справочник стран",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        OutlinedTextField(
            value = textSearch,
            onValueChange = onSearchChange,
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
                .background(Color(0xFFB8CCD6))
                .padding(horizontal = 12.dp)
                .padding(bottom = 10.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFB8CCD6))
                .padding(horizontal = 12.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterDropdownButton(
                label = "Регион",
                options = regions,
                selected = selectedRegion,
                onSelected = onRegionSelected,
                modifier = Modifier.weight(1f)
            )
            FilterDropdownButton(
                label = "Валюта",
                options = currencies,
                selected = selectedCurrency,
                onSelected = onCurrencySelected,
                modifier = Modifier.weight(1f)
            )
            FavoriteToggleButton(
                isFavoriteOnly = showFavoritesOnly,
                onClick = onToggleFavoritesOnly,
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider(
            modifier = Modifier
                .background(Color(0xFFCFDDE4))
                .padding(vertical = 10.dp, horizontal = 12.dp),
            thickness = 3.dp,
            color = Color.Black
        )

        LazyColumn(
            Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(displayedCountries, key = { it.uuid }) { country ->
                val isFavorite = country.uuid in favoriteIds
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(75.dp)
                        .padding(horizontal = 12.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color = Color(0xFFced5d9))
                        .clickable { onCountryClick(country.uuid) },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(Modifier.width(16.dp))
                        Text(
                            text = country.names.native.rus.common,
                            fontSize = 30.sp,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { onToggleCountryFavorite(country.uuid) }
                        ) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = if (isFavorite) "Убрать из избранного" else "В избранное",
                                tint = if (isFavorite) Color.Red else Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterDropdownButton(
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
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(1.dp, Color.Black),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.Transparent,
                contentColor = Color.Black
            ),
            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Default.Tune,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = selected ?: label,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = Color.Black
        ) {
            DropdownMenuItem(
                text = { Text("Все", color = Color.White) },
                onClick = {
                    onSelected(null)
                    expanded = false
                }
            )
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option, color = Color.White) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
@Composable
private fun FavoriteToggleButton(
    isFavoriteOnly: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(38.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (isFavoriteOnly) Color(0xFFD32F2F) else Color.Black
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (isFavoriteOnly) Color(0xFFFFEBEE) else Color.Transparent,
            contentColor = if (isFavoriteOnly) Color(0xFFD32F2F) else Color.Black
        ),
        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = if (isFavoriteOnly) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = "Избранное",
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = "Избранное",
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DirectoryCountryScreen() {
    StartScreen(
        displayedCountries = emptyList(),
        regions = listOf("Asia", "Europe"),
        currencies = listOf("RUB", "KZT"),
        textSearch = "",
        selectedRegion = null,
        selectedCurrency = null,
        onSearchChange = {},
        onRegionSelected = {},
        onCurrencySelected = {},
        onCountryClick = {},
        favoriteIds = emptySet(),
        showFavoritesOnly = false,
        onToggleFavoritesOnly = {},
        onToggleCountryFavorite = {}
    )
}