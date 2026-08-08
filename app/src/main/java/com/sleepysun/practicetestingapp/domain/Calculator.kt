package com.sleepysun.practicetestingapp.domain

import javax.inject.Inject

/**
 * Arithmetic used by the calculator screen.
 *
 * Declared as an interface purely so tests can substitute a fake and assert that the ViewModel
 * *delegates* the arithmetic rather than computing it inline.
 */
interface Calculator {
    fun add(a: Double, b: Double): Double
}

class DefaultCalculator @Inject constructor() : Calculator {
    override fun add(a: Double, b: Double): Double = a + b
}
