package com.example.paisesdelmundo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.paisesdelmundo.ui.screens.PaisesScreen
import com.example.paisesdelmundo.ui.theme.PaisesDelMundoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            PaisesDelMundoTheme {

                PaisesScreen()

            }

        }

    }
}