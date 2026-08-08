package com.sleepysun.practicetestingapp.navigation

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.navigation.compose.ComposeNavigator
import androidx.navigation.testing.TestNavHostController
import androidx.test.core.app.ApplicationProvider
import com.sleepysun.practicetestingapp.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule

/**
 * Navigation tests driving a [TestNavHostController], which lets assertions read
 * `navController.currentBackStackEntry` directly instead of inferring the destination from the UI.
 */
@HiltAndroidTest
class NavigationTest {

    // Rule order is MANDATORY — see CalculatorScreenTest for why.
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    private lateinit var navController: TestNavHostController

    @Before
    fun setUp() {
        hiltRule.inject()
        composeRule.setContent {
            navController = TestNavHostController(ApplicationProvider.getApplicationContext())
            navController.navigatorProvider.addNavigator(ComposeNavigator())
            AppNavHost(navController = navController)
        }
    }

    // TODO: write tests. Tap CalculatorTestTags.HISTORY_BUTTON, then assert the destination with
    //  navController.currentBackStackEntry?.toRoute<HistoryRoute>() or by checking
    //  currentDestination?.hasRoute<HistoryRoute>(). Also cover popBackStack via the back button
    //  and HistoryRoute(highlightId = ...) argument passing.
}
