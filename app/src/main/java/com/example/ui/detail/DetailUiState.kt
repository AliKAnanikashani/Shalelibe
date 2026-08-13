package com.example.ui.detail

import com.example.domain.model.KnowledgeItem

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(
        val item: KnowledgeItem,
        val isDeepReadingMode: Boolean = false
    ) : DetailUiState
    data class Error(val message: String) : DetailUiState
}
