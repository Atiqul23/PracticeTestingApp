package com.sleepysun.practicetestingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sleepysun.practicetestingapp.navigation.AppNavHost
import com.sleepysun.practicetestingapp.ui.theme.PracticeTestingAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTestingAppTheme {
                AppNavHost()
            }
        }
    }
}
