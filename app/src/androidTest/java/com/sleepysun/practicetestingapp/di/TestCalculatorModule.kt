package com.sleepysun.practicetestingapp.di

/**
 * Reference for replacing production bindings in instrumented tests.
 *
 * Uncomment to swap the whole [CalculatorModule] out for fakes. Any test class that should see the
 * replacement just needs `@HiltAndroidTest` — `@TestInstallIn` applies graph-wide, so prefer it over
 * `@UninstallModules` unless you want the override scoped to a single test class.
 *
 * Note the shapes have to match the originals: `@Binds` for the two interfaces Hilt can construct,
 * `@Provides` in a companion object for the repository.
 */
/*
@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [CalculatorModule::class],
)
abstract class TestCalculatorModule {

    @Binds
    abstract fun bindCalculator(impl: FakeCalculator): Calculator

    @Binds
    abstract fun bindInputValidator(impl: DefaultInputValidator): InputValidator

    companion object {
        @Provides
        @Singleton
        fun provideHistoryRepository(): HistoryRepository = object : HistoryRepository {
            override fun entries() = listOf(
                CalculationEntry(id = "fake-1", expression = "1 + 1", result = "2"),
            )
        }
    }
}

/** Hilt has to be able to construct the fake, so it needs an @Inject constructor. */
class FakeCalculator @Inject constructor() : Calculator {
    var lastA: Double? = null
    var lastB: Double? = null
    override fun add(a: Double, b: Double): Double {
        lastA = a
        lastB = b
        return 42.0
    }
}
*/
