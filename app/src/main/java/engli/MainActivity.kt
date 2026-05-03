package com.example.engli

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import engli.ui.WordScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WordScreen()
        }
    }
}