package com.nahwumastery.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nahwumastery.app.ui.navigation.NahwuNavGraph
import com.nahwumastery.app.ui.theme.NahwuMasteryTheme
import com.nahwumastery.app.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsState()

            NahwuMasteryTheme(darkTheme = isDarkMode) {
                NahwuNavGraph(viewModel = viewModel)
            }
        }
    }
}
