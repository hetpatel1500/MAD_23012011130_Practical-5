package com.example.mad_23012011130_practical_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.mad_23012011130_practical_5.ui.theme.MAD_23012011130_Practical5Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MAD_23012011130_Practical5Theme() {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}