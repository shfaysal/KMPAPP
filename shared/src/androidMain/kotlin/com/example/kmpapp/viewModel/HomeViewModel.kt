package com.example.kmpapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kmpapp.domain.GreetingUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val greetingUseCase: GreetingUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow("Initial State")
    val uiState: StateFlow<String> = _uiState.asStateFlow()

    init {
        updateMessage()
    }

    private fun updateMessage() {
        viewModelScope.launch {
            val message = greetingUseCase.message("Home")
            _uiState.update { message }
        }
    }
}

