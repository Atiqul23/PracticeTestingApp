package com.sleepysun.practicetestingapp.presentation

import com.sleepysun.practicetestingapp.domain.InputError

/**
 * Everything the calculator screen renders, as one immutable snapshot.
 *
 * Errors are carried as [InputError] rather than as text so the ViewModel never needs a `Context`;
 * the composable resolves them against `strings.xml`.
 */
data class CalculatorUiState(
    val firstNumber: String = "",
    val secondNumber: String = "",
    val firstNumberError: InputError? = null,
    val secondNumberError: InputError? = null,
    val result: String? = null,
) {
    /** Derived rather than stored, so it can never drift out of sync with the two fields. */
    val isCalculateEnabled: Boolean
        get() = firstNumber.isNotBlank() && secondNumber.isNotBlank()
}
