package com.example.ujianpraktikumpam1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.ujianpraktikumpam1.ui.navigation.AppNavHost
import com.example.ujianpraktikumpam1.ui.theme.Ujianpraktikumpam1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ujianpraktikumpam1Theme {
                val navController = rememberNavController()

                AppNavHost(navController = navController)
            }
        }
    }
}