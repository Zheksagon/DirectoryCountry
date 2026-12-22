package com.example.directorycountry.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Composable
fun StartScreen(
    onCountryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var textSearch by remember { mutableStateOf("") }

    val countries = listOf("Россия", "Украина", "Эстония", "Китай", "Венгрия", "Казахстан", "Узбекистан", "Кыргызстан")
    // Здесь начинает отрисовываться экран
    Column(
        Modifier.fillMaxSize()
    ) {
        // Заголовок
        Text(
            text = "Справочник стран",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp, bottom = 8.dp)

        )

        // Поисковая строка
        OutlinedTextField(
            value = textSearch,
            onValueChange = { textSearch = it },
            label = { Text("Поиск стран") },
            placeholder = { Text("Введите название страны") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        )

        // Динамический список
        LazyColumn(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Цикл который позволяет вывести все страны с переменной counties
            items(countries.sorted()){country ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(75.dp)
                        .padding(horizontal = 12.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color = Color(0xFFced5d9))
                        .clickable { onCountryClick(country) },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Иконка",
                            modifier = Modifier
                                .size(40.dp)
                        )
                        // Название страны
                        Spacer(Modifier.width(16.dp))
                        Text(
                            country,
                            fontSize = 28.sp,
                        )
                    }
                    // Иконки

                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DirectoryCountryScreen() {
    StartScreen(
        onCountryClick = {}
    )
}