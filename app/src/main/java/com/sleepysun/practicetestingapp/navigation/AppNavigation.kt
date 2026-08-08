package com.sleepysun.practicetestingapp.navigation

import androidx.annotation.Keep
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.sleepysun.practicetestingapp.presentation.CalculatorViewModel
import com.sleepysun.practicetestingapp.presentation.HistoryViewModel
import kotlinx.serialization.Serializable
// Aliased: the nav destination below and the stateful composable share the name CalculatorRoute.
import com.sleepysun.practicetestingapp.presentation.CalculatorRoute as CalculatorScreenRoute
import com.sleepysun.practicetestingapp.presentation.HistoryRoute as HistoryScreenRoute

/**
 * Type-safe navigation destinations.
 *
 * `@Keep` stops R8 stripping these — the serializer generated for each route is looked up
 * reflectively, so without it a minified build fails to resolve the destination.
 */
@Keep
@Serializable
data object CalculatorRoute

@Keep
@Serializable
data class HistoryRoute(val highlightId: String? = null)

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = CalculatorRoute,
        modifier = modifier,
    ) {
        composable<CalculatorRoute> {
            val viewModel: CalculatorViewModel = hiltViewModel()
            CalculatorScreenRoute(
                viewModel = viewModel,
                onHistoryClick = { navController.navigate(HistoryRoute()) },
            )
        }

        composable<HistoryRoute> { entry ->
            val args = entry.toRoute<HistoryRoute>()
            val viewModel: HistoryViewModel = hiltViewModel()
            HistoryScreenRoute(
                viewModel = viewModel,
                highlightId = args.highlightId,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
