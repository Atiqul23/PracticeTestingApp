package com.sleepysun.practicetestingapp.di

import com.sleepysun.practicetestingapp.domain.Calculator
import com.sleepysun.practicetestingapp.domain.DefaultCalculator
import com.sleepysun.practicetestingapp.domain.DefaultHistoryRepository
import com.sleepysun.practicetestingapp.domain.DefaultInputValidator
import com.sleepysun.practicetestingapp.domain.HistoryRepository
import com.sleepysun.practicetestingapp.domain.InputValidator
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Bindings for the calculator feature.
 *
 * Uses `@Binds` for the two interfaces whose implementations Hilt can construct itself, and
 * `@Provides` for the repository — two different shapes to practise overriding with `@TestInstallIn`.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class CalculatorModule {

    @Binds
    abstract fun bindCalculator(impl: DefaultCalculator): Calculator

    @Binds
    abstract fun bindInputValidator(impl: DefaultInputValidator): InputValidator

    companion object {
        @Provides
        @Singleton
        fun provideHistoryRepository(): HistoryRepository = DefaultHistoryRepository()
    }
}
