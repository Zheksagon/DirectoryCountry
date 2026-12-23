package com.example.directorycountry

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.directorycountry.ui.DirectoryCountryViewModel
import com.example.directorycountry.ui.screens.NavCountryApp
import com.example.directorycountry.ui.screens.StartScreen
import com.example.directorycountry.ui.theme.DirectoryCountryTheme

class MainActivity : ComponentActivity() {

private val viewModel: DirectoryCountryViewModel by viewModels()

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    setContent {
        DirectoryCountryTheme {
                NavCountryApp(viewModel = viewModel)
            }
        }
    }
}
