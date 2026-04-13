package com.test.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

sealed class SumUiState {
    object Idle : SumUiState()
    object Loading : SumUiState()
    data class Success(val result: Double) : SumUiState()
    data class Error(val message: String) : SumUiState()
}

open class SumViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<SumUiState>(SumUiState.Idle)
    open val uiState: StateFlow<SumUiState> = _uiState.asStateFlow()

    var testDelay: Long? = null

    open fun calculateSum(num1: Double, num2: Double) {
        viewModelScope.launch {
            _uiState.value = SumUiState.Loading
            
            // Random delay between 5000ms and 30000ms
            val delayMillis = testDelay ?: Random.nextLong(5000, 30001)
            delay(delayMillis)

            val sum = num1 + num2
            if (sum in 0.0..100.0) {
                _uiState.value = SumUiState.Success(sum)
            } else {
                _uiState.value = SumUiState.Error("Oops! Something went wrong with the calculation.")
            }
        }
    }
    
    fun resetToIdle() {
        _uiState.value = SumUiState.Idle
    }
}
