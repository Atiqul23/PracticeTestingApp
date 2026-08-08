package com.sleepysun.practicetestingapp.domain

/**
 * Test double for [Calculator].
 *
 * Returns a canned [result] and records what it was called with, so ViewModel tests can assert the
 * ViewModel *delegates* the arithmetic instead of re-implementing it.
 */
class FakeCalculator(
    var result: Double = 0.0,
) : Calculator {

    var callCount: Int = 0
        private set
    var lastA: Double? = null
        private set
    var lastB: Double? = null
        private set

    override fun add(a: Double, b: Double): Double {
        callCount++
        lastA = a
        lastB = b
        return result
    }
}
