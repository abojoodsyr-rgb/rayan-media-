package com.rayan.rayantube

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.rayan.rayantube.navigation.RayantubeNavGraph
import com.rayan.rayantube.ui.components.RayantubeBottomBar
import com.rayan.rayantube.ui.theme.RayantubeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var darkModeEnabled by rememberSaveable { mutableStateOf(false) }
            val navController = rememberNavController()

            RayantubeTheme(darkTheme = darkModeEnabled) {
                Scaffold(
                    bottomBar = { RayantubeBottomBar(navController) }
                ) { innerPadding ->
                    RayantubeNavGraph(
                        navController = navController,
                        darkModeEnabled = darkModeEnabled,
                        onDarkModeChange = { darkModeEnabled = it },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
