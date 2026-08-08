package com.sleepysun.practicetestingapp

import android.app.Application
import android.content.Context
import androidx.test.runner.AndroidJUnitRunner
import dagger.hilt.android.testing.HiltTestApplication

/**
 * Swaps [CalculatorApp] for [HiltTestApplication] during instrumented tests, so `@TestInstallIn`
 * and `@UninstallModules` can rebuild the dependency graph per test.
 *
 * Wired up via `testInstrumentationRunner` in app/build.gradle.kts.
 */
class HiltTestRunner : AndroidJUnitRunner() {
    override fun newApplication(
        cl: ClassLoader?,
        className: String?,
        context: Context?,
    ): Application = super.newApplication(cl, HiltTestApplication::class.java.name, context)
}
