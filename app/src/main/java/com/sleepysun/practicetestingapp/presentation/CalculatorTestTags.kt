package com.sleepysun.practicetestingapp.presentation

/** Stable handles for UI tests, applied with `Modifier.testTag(...)`. */
object CalculatorTestTags {
    const val FIRST_NUMBER_FIELD = "first_number_field"
    const val SECOND_NUMBER_FIELD = "second_number_field"
    const val FIRST_NUMBER_ERROR = "first_number_error"
    const val SECOND_NUMBER_ERROR = "second_number_error"
    const val CALCULATE_BUTTON = "calculate_button"
    const val CLEAR_BUTTON = "clear_button"
    const val RESULT_TEXT = "result_text"
    const val RESULT_CARD = "result_card"
    const val HISTORY_BUTTON = "history_button"
}

/** Handles for the history destination, so navigation tests can assert where they landed. */
object HistoryTestTags {
    const val HISTORY_SCREEN = "history_screen"
    const val HISTORY_LIST = "history_list"
    const val BACK_BUTTON = "history_back_button"
}
