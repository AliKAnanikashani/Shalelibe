package com.example.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.domain.model.KnowledgeItem
import com.example.domain.repository.KnowledgeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val itemId: String,
    private val repository: KnowledgeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadItem()
    }

    fun loadItem() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            val item = repository.getItemById(itemId)
            if (item != null) {
                _uiState.value = DetailUiState.Success(item = item)
            } else {
                _uiState.value = DetailUiState.Error("محتوای مورد نظر یافت نشد.")
            }
        }
    }

    fun toggleFavorite() {
        val currentState = _uiState.value
        if (currentState is DetailUiState.Success) {
            viewModelScope.launch {
                val newFav = !currentState.item.isFavorite
                repository.toggleFavorite(itemId, newFav)
                _uiState.value = currentState.copy(
                    item = currentState.item.copy(isFavorite = newFav)
                )
            }
        }
    }

    fun toggleReadStatus() {
        val currentState = _uiState.value
        if (currentState is DetailUiState.Success) {
            viewModelScope.launch {
                val newRead = !currentState.item.isRead
                repository.toggleReadStatus(itemId, newRead)
                _uiState.value = currentState.copy(
                    item = currentState.item.copy(isRead = newRead)
                )
            }
        }
    }

    fun deleteCurrentItem(onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.deleteItem(itemId)
            onSuccess()
        }
    }

    fun toggleDeepReadingMode() {
        val currentState = _uiState.value
        if (currentState is DetailUiState.Success) {
            _uiState.value = currentState.copy(
                isDeepReadingMode = !currentState.isDeepReadingMode
            )
        }
    }

    companion object {
        fun provideFactory(
            itemId: String,
            repository: KnowledgeRepository
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return DetailViewModel(itemId, repository) as T
            }
        }
    }
}
