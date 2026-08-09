package com.sleepysun.practicetestingapp.presentation

import com.google.common.truth.Truth.assertThat
import com.sleepysun.practicetestingapp.domain.DefaultInputValidator
import com.sleepysun.practicetestingapp.domain.FakeCalculator
import org.junit.Before
import org.junit.Test

class CalculatorViewModelTest {
    // TODO: write tests. FakeCalculator and DefaultInputValidator live in
    //  com.sleepysun.practicetestingapp.domain; junit4, truth, turbine and
    //  kotlinx-coroutines-test are all on the test classpath.

    private lateinit var viewModel: CalculatorViewModel
    private lateinit var fakeCalculator: FakeCalculator

    @Before
    fun setUp(){
        // Initialize the ViewModel with a FakeCalculator and DefaultInputValidator
        fakeCalculator = FakeCalculator()
//        val fakeCalculator = com.sleepysun.practicetestingapp.domain.DefaultCalculator()
        val defaultInputValidator = DefaultInputValidator()
        viewModel = CalculatorViewModel(fakeCalculator, defaultInputValidator)
    }

    @Test
    fun `initial state should be empty`(){
        val state = viewModel.uiState.value
        assertThat(state.firstNumber).isEqualTo("")
        assertThat(state.secondNumber).isEqualTo("")
        assertThat(state.firstNumberError).isNull()
        assertThat(state.secondNumberError).isNull()
        assertThat(state.result).isNull()
    }

    @Test
    fun `changing first number updates first number`(){

        viewModel.onFirstNumberChange("5")
        val state = viewModel.uiState.value
        assertThat("5").isEqualTo(state.firstNumber)
    }

    @Test
    fun `changing second number updates second number`(){

        viewModel.onSecondNumberChange("3")
        val state = viewModel.uiState.value
        assertThat("3").isEqualTo(state.secondNumber)
    }

    @Test
    fun `calculate click with valid inputs updates result`(){
        fakeCalculator.result = 8.0
        viewModel.onFirstNumberChange("5")
        viewModel.onSecondNumberChange("3")
        viewModel.onCalculateClick()

        val state = viewModel.uiState.value
        assertThat(state.result).isEqualTo("8")
    }

    @Test
    fun `clear click, state should be empty`(){
        viewModel.onClearClick()
        val state = viewModel.uiState.value
        assertThat(state.firstNumber).isEqualTo("")
        assertThat(state.secondNumber).isEqualTo("")
        assertThat(state.firstNumberError).isNull()
        assertThat(state.secondNumberError).isNull()
        assertThat(state.result).isNull()
    }
}
