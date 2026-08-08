package com.sleepysun.practicetestingapp.domain

/** One previously performed calculation. */
data class CalculationEntry(
    val id: String,
    val expression: String,
    val result: String,
)

/**
 * Source of past calculations for the history screen.
 *
 * Backed by a fixed sample list for now — the calculator does not record into it, because that
 * would mean adding a constructor parameter to `CalculatorViewModel`.
 */
interface HistoryRepository {
    fun entries(): List<CalculationEntry>
}

class DefaultHistoryRepository : HistoryRepository {
    override fun entries(): List<CalculationEntry> = SampleEntries

    private companion object {
        val SampleEntries = listOf(
            CalculationEntry(id = "1", expression = "3 + 5", result = "8"),
            CalculationEntry(id = "2", expression = "-2.5 + 1.5", result = "-1"),
            CalculationEntry(id = "3", expression = "10 + 0.25", result = "10.25"),
            CalculationEntry(id = "4", expression = "100 + 200", result = "300"),
        )
    }
}
