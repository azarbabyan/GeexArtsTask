package com.arturzarbabyan.geexartstask.ui.screens.colorchooserwithvm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class ColorChooserViewModel(
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    companion object {
        private const val KEY_SELECTED_COLOR = "selected_color"
    }

    var selectedColor by mutableStateOf(savedStateHandle[KEY_SELECTED_COLOR] ?: "None")
        private set

    fun select(color: String) {
        selectedColor = color
        savedStateHandle[KEY_SELECTED_COLOR] = color
    }

}