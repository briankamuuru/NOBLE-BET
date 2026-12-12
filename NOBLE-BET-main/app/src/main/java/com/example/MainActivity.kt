package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.data.repository.PredictionRepositoryImpl
import com.example.navigation.NobleNavApp
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NobleWhite

class MainActivity : ComponentActivity() {
    private val repository = PredictionRepositoryImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = NobleWhite
                ) {
                    NobleNavApp(repository = repository)
                }
            }
        }
    }
}
