package com.example.yearprogress.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.yearprogress.repository.WidgetSelectionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WidgetSelectionViewModel(
    private val repository: WidgetSelectionRepository,
    private val onVariantUpdated: suspend () -> Unit = {}
) : ViewModel() {

    val selectionVariant: Flow<Int> = repository.selectedVariantFlow

    fun selectVariant(id: Int) {
        viewModelScope.launch {
            repository.setSelectedVariant(id)
            onVariantUpdated()
        }
    }

    class Factory(
        private val repository: WidgetSelectionRepository,
        private val onVariantUpdated: suspend () -> Unit = {}
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(WidgetSelectionViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return WidgetSelectionViewModel(repository, onVariantUpdated) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
