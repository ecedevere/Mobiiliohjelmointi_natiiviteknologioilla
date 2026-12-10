package com.example.viikkotehtava4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.viikkotehtava4.navigation.AppNavigation
import com.example.viikkotehtava4.ui.theme.Viikkotehtava4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkotehtava4Theme {
                AppNavigation()
            }
        }
    }
}
