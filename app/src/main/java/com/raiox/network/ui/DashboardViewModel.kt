package com.raiox.network.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raiox.network.data.repository.ScanRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: ScanRepository
) : ViewModel() {
    val demoMode = repository.demoMode.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = true
    )

    fun setDemoMode(enabled: Boolean) {
        viewModelScope.launch { repository.setDemoMode(enabled) }
    }

    fun addDemoRecord() {
        viewModelScope.launch {
            repository.saveDemoEntry(
                module = "FEIXE.PAYLOAD",
                target = "local-demo",
                summary = "Registo demonstrativo criado pelo painel inicial."
            )
        }
    }
}
