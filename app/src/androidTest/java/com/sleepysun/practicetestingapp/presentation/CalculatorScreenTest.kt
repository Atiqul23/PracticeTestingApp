package com.sleepysun.practicetestingapp.presentation

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.junit4.createComposeRule
import com.google.common.truth.Truth.assertThat
import com.sleepysun.practicetestingapp.MainActivity
import com.sleepysun.practicetestingapp.domain.Calculator
import com.sleepysun.practicetestingapp.domain.InputValidator
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject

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

    @Inject
    lateinit var calculator: Calculator

    @Inject
    lateinit var validator: InputValidator

    private lateinit var viewModel: CalculatorViewModel

    @Before
    fun setUp() {
        hiltRule.inject()

        viewModel = CalculatorViewModel(calculator, validator)
    }

    // TODO: write tests against the injected graph.

    @Test
    fun validInputs_calculateClick_updatesResult() {
        // Arrange: set up the ViewModel with valid inputs
        viewModel.onFirstNumberChange("5")
        viewModel.onSecondNumberChange("3")

        // Act: simulate a click on the calculate button
        viewModel.onCalculateClick()

        // Assert: verify that the result is updated correctly
        val state = viewModel.uiState.value
        assertThat(state.result).isEqualTo("8") // Assuming the calculator adds 5 + 3 correctly
        assertThat(state.firstNumberError).isNull()
        assertThat(state.secondNumberError).isNull()
    }

    @Test
    fun floatingPoint_calculateClick_updatesRealResult() {
        // Arrange: set up the ViewModel with valid inputs
        viewModel.onFirstNumberChange("5.5")
        viewModel.onSecondNumberChange("3.25")

        // Act: simulate a click on the calculate button
        viewModel.onCalculateClick()

        // Assert: verify that the result is updated correctly
        val state = viewModel.uiState.value
        assertThat(state.result).isEqualTo("8.75")
        assertThat(state.firstNumberError).isNull()
        assertThat(state.secondNumberError).isNull()
    }

    @Test
    fun clearButton_Click_ClearResult() {
        // Arrange: set up the ViewModel with valid inputs
        viewModel.onFirstNumberChange("5.5")
        viewModel.onSecondNumberChange("3.25")

        // Act: simulate a click on the calculate button
        viewModel.onCalculateClick()

        // Assert: verify that the result is updated correctly
        val state = viewModel.uiState.value
        assertThat(state.result).isEqualTo("8.75")
        assertThat(state.firstNumberError).isNull()
        assertThat(state.secondNumberError).isNull()

        viewModel.onClearClick()

        val state1 = viewModel.uiState.value

        assertThat(state1.result).isNull()
        assertThat(state1.firstNumber).isEmpty()
        assertThat(state1.secondNumber).isEmpty()
        assertThat(state1.firstNumberError).isNull()
        assertThat(state1.secondNumberError).isNull()
        assertThat(state1.isCalculateEnabled).isFalse()
    }


}
