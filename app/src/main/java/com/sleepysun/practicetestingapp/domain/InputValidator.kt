package com.sleepysun.practicetestingapp.domain

import javax.inject.Inject

/** Why a piece of user input could not be turned into a number. */
sealed interface InputError {
    data object Empty : InputError
    data object NotANumber : InputError
}

sealed interface ValidationResult {
    data class Valid(val value: Double) : ValidationResult
    data class Invalid(val error: InputError) : ValidationResult
}

interface InputValidator {
    fun validate(input: String): ValidationResult
}

class DefaultInputValidator @Inject constructor() : InputValidator {
    override fun validate(input: String): ValidationResult {
        val trimmed = input.trim()
        return when {
            trimmed.isEmpty() -> ValidationResult.Invalid(InputError.Empty)
            else -> trimmed.toDoubleOrNull()
                ?.let(ValidationResult::Valid)
                ?: ValidationResult.Invalid(InputError.NotANumber)
        }
    }
}
