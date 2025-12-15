package com.example.sprawdzian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.sprawdzian.ui.screen.RecipeScreen
import com.example.sprawdzian.ui.theme.SprawdzianTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SprawdzianTheme {
                RecipeScreen()
            }
        }
    }
}
