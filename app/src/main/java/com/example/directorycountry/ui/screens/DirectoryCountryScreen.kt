package com.example.directorycountry.ui.screens

import android.R.attr.name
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
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.rememberNavController
import com.example.directorycountry.data.Country
import com.example.directorycountry.ui.DirectoryCountryViewModel
import kotlin.String
import kotlin.collections.List
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import com.example.directorycountry.R


enum class CountryScreens {
    Start,
    Info
}

@Composable
fun NavCountryApp(
    viewModel: DirectoryCountryViewModel,
    navController: NavHostController = rememberNavController()
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innnerPadding ->
        NavHost(
            navController = navController,
            startDestination = CountryScreens.Start.name,
            modifier = Modifier.padding(innnerPadding)
        ) {
            composable(route = CountryScreens.Start.name) {
                StartScreen(
                    displayedCountries = viewModel.displayedCountries,
                    regions = viewModel.regions,
                    currencies = viewModel.currencies,
                    favoriteIds = viewModel.favoriteIds,
                    textSearch = viewModel.textSearch,
                    selectedRegion = viewModel.selectedRegion,
                    selectedCurrency = viewModel.selectedCurrency,
                    showFavoritesOnly = viewModel.showFavoritesOnly,
                    isLoading = viewModel.isLoading,
                    errorMessage = viewModel.errorMessage,
                    onRetry = viewModel::loadCountries,
                    onSearchChange = viewModel::onSearchChange,
                    onRegionSelected = viewModel::onRegionSelected,
                    onCurrencySelected = viewModel::onCurrencySelected,
                    onToggleFavoritesOnly = viewModel::onToggleFavoritesOnly,
                    onToggleCountryFavorite = viewModel::onToggleCountryFavorite,
                    onCountryClick = { countryUuid ->
                        navController.navigate("${CountryScreens.Info.name}/$countryUuid")
                    }
                )
            }

            composable(
                route = "${CountryScreens.Info.name}/{countryUuid}",
                arguments = listOf(navArgument("countryUuid") { type = NavType.StringType })
            ) { backStackEntry ->
                val uuid = backStackEntry.arguments?.getString("countryUuid")
                val country = viewModel.allCountries.find { it.uuid == uuid }

                val bordersText = country?.let { viewModel.getBordersText(it.borders) } ?: "Нет данных"
                InfoScreen(
                    country = country,
                    bordersText = bordersText,
                    onBackClick = { navController.navigateUp() }
                )

            }
        }
    }
}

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
    isLoading: Boolean,
    errorMessage: String?,
    onRetry: () -> Unit,
    onSearchChange: (String) -> Unit,
    onRegionSelected: (String?) -> Unit,
    onCurrencySelected: (String?) -> Unit,
    onToggleFavoritesOnly: () -> Unit,
    onToggleCountryFavorite: (String) -> Unit,
    onCountryClick: (String) -> Unit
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

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            errorMessage != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = errorMessage,
                        color = Color.Red,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = onRetry) {
                        Text("Повторить")
                    }
                }
            }
            else -> {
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
                                AsyncImage(
                                    model = country.flag?.urlPng,
                                    contentDescription = "Флаг ${country.displayName}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .width(52.dp)
                                        .height(36.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                )
                                Spacer(Modifier.width(16.dp))
                                Text(
                                    text = country.displayName,
                                    fontSize = 20.sp,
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
        isLoading = false,
        errorMessage = null,
        onRetry = {},
        onToggleFavoritesOnly = {},
        onToggleCountryFavorite = {}
    )
}