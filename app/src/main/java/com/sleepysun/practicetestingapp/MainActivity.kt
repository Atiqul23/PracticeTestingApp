package com.sleepysun.practicetestingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.sleepysun.practicetestingapp.domain.RealCalculator
import com.sleepysun.practicetestingapp.domain.RealInputValidator
import com.sleepysun.practicetestingapp.presentation.CalculatorRoute
import com.sleepysun.practicetestingapp.presentation.CalculatorViewModel
import com.sleepysun.practicetestingapp.ui.theme.PracticeTestingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeTestingAppTheme {
                val viewModel: CalculatorViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer {
                            CalculatorViewModel(RealCalculator(), RealInputValidator())
                        }
                    }
                )
                CalculatorRoute(viewModel = viewModel)


            }
        }
    }
}
