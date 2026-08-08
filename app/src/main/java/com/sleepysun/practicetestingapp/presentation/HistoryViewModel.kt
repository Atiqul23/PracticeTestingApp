package com.sleepysun.practicetestingapp.presentation

import androidx.lifecycle.ViewModel
import com.sleepysun.practicetestingapp.domain.CalculationEntry
import com.sleepysun.practicetestingapp.domain.HistoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class HistoryViewModel @Inject constructor(
    repository: HistoryRepository,
) : ViewModel() {

    private val _entries = MutableStateFlow(repository.entries())
    val entries: StateFlow<List<CalculationEntry>> = _entries.asStateFlow()
}
