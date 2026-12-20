package com.example.directorycountry

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.input.key.Key.Companion.D
import com.example.directorycountry.ui.screens.DirectoryCountryScreen
import com.example.directorycountry.ui.screens.StartScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StartScreen(onCountryClick = { country ->
                Log.d("Countries", "Нажали на $country")
                }
            )
        }
    }
}