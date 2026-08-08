package com.sleepysun.practicetestingapp.presentation

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import com.sleepysun.practicetestingapp.MainActivity
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule

/**
 * Pattern 1 — no Hilt.
 *
 * Drives the stateless [CalculatorScreen] with hand-made [CalculatorUiState] and lambdas. Fastest
 * to run and the right place for pure rendering/interaction assertions.
 */
class CalculatorScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    // TODO: write tests. Call composeRule.setContent { CalculatorScreen(uiState = ..., ...) } with
    //  a fake CalculatorUiState, then find nodes via CalculatorTestTags.
}

/**
 * Pattern 2 — the real app graph, injected by Hilt.
 *
 * Launches [MainActivity], so this exercises AppNavHost, the real ViewModels and whatever bindings
 * are installed (optionally replaced via @TestInstallIn — see di/TestCalculatorModule.kt).
 */
@HiltAndroidTest
class CalculatorScreenHiltTest {

    // Rule order is MANDATORY: HiltAndroidRule must run first (order = 0) so the component is
    // built before the activity launches at order = 1. Swapping them fails at runtime.
    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    // TODO: write tests against the injected graph.
}
