package com.sleepysun.practicetestingapp.presentation

import androidx.lifecycle.ViewModel
import com.sleepysun.practicetestingapp.domain.Calculator
import com.sleepysun.practicetestingapp.domain.InputValidator
import com.sleepysun.practicetestingapp.domain.ValidationResult
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.absoluteValue

/**
 * Holds the calculator screen state.
 *
 * Both collaborators are constructor parameters so tests can pass fakes. Every update is
 * synchronous — no coroutine is launched — which keeps unit tests free of dispatcher setup.
 *
 * Hilt supplies the collaborators in the app; the constructor stays plain so JVM unit tests can
 * still build one directly with hand-made fakes.
 */
@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculator: Calculator,
    private val validator: InputValidator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun onFirstNumberChange(value: String) {
        // Dropping the result on every keystroke: a sum for the *previous* inputs is misleading.
        _uiState.update { it.copy(firstNumber = value, firstNumberError = null, result = null) }
    }

    fun onSecondNumberChange(value: String) {
        _uiState.update { it.copy(secondNumber = value, secondNumberError = null, result = null) }
    }

    fun onCalculateClick() {
        val state = _uiState.value
        val first = validator.validate(state.firstNumber)
        val second = validator.validate(state.secondNumber)

        _uiState.update {
            it.copy(
                firstNumberError = (first as? ValidationResult.Invalid)?.error,
                secondNumberError = (second as? ValidationResult.Invalid)?.error,
                result = if (first is ValidationResult.Valid && second is ValidationResult.Valid) {
                    calculator.add(first.value, second.value).format()
                } else {
                    null
                },
            )
        }
    }

    fun onClearClick() {
        _uiState.value = CalculatorUiState()
    }
}

/** Renders whole numbers without a trailing `.0` ("8" rather than "8.0"), keeping decimals intact. */
private fun Double.format(): String = when {
    !isFinite() -> toString()
    this % 1.0 == 0.0 && absoluteValue < Long.MAX_VALUE.toDouble() -> toLong().toString()
    else -> toString()
}
