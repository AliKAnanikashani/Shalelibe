package com.example.ui.inbox

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.domain.model.KnowledgeItem
import com.example.domain.model.SourceType
import com.example.domain.repository.KnowledgeRepository
import com.example.domain.util.UrlParser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * فیلتر دسته‌بندی منبع
 */
enum class SourceFilter(val titleFa: String, val sourceType: SourceType?) {
    ALL(titleFa = "همه", sourceType = null),
    YOUTUBE(titleFa = "یوتیوب", sourceType = SourceType.YOUTUBE),
    X_TWITTER(titleFa = "ایکس (توییتر)", sourceType = SourceType.X_TWITTER),
    TELEGRAM(titleFa = "تلگرام", sourceType = SourceType.TELEGRAM),
    WEB(titleFa = "وب‌سایت", sourceType = SourceType.WEB)
}

/**
 * وضعیت رابط کاربری صندوق دانش
 */
data class InboxUiState(
    val items: List<KnowledgeItem> = emptyList(),
    val filteredItems: List<KnowledgeItem> = emptyList(),
    val selectedFilter: SourceFilter = SourceFilter.ALL,
    val selectedItemForDetail: KnowledgeItem? = null,
    val isAddDialogOpen: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class InboxViewModel(
    private val repository: KnowledgeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(InboxUiState(isLoading = true))
    val uiState: StateFlow<InboxUiState> = _uiState.asStateFlow()

    init {
        observeInboxItems()
    }

    private fun observeInboxItems() {
        viewModelScope.launch {
            repository.getInboxItems().collectLatest { items ->
                _uiState.update { current ->
                    current.copy(
                        items = items,
                        filteredItems = filterItems(items, current.selectedFilter),
                        isLoading = false
                    )
                }
            }
        }
    }

    fun setFilter(filter: SourceFilter) {
        _uiState.update { current ->
            current.copy(
                selectedFilter = filter,
                filteredItems = filterItems(current.items, filter)
            )
        }
    }

    private fun filterItems(items: List<KnowledgeItem>, filter: SourceFilter): List<KnowledgeItem> {
        val targetSource = filter.sourceType ?: return items
        return items.filter { it.sourceType == targetSource }
    }

    fun selectItem(item: KnowledgeItem?) {
        _uiState.update { it.copy(selectedItemForDetail = item) }
        if (item != null && !item.isRead) {
            markAsRead(item.id, true)
        }
    }

    fun markAsRead(itemId: String, isRead: Boolean) {
        viewModelScope.launch {
            repository.toggleReadStatus(itemId, isRead)
        }
    }

    fun deleteItem(itemId: String) {
        viewModelScope.launch {
            repository.deleteItem(itemId)
            if (_uiState.value.selectedItemForDetail?.id == itemId) {
                _uiState.update { it.copy(selectedItemForDetail = null) }
            }
        }
    }

    fun openAddDialog() {
        _uiState.update { it.copy(isAddDialogOpen = true, errorMessage = null) }
    }

    fun closeAddDialog() {
        _uiState.update { it.copy(isAddDialogOpen = false, errorMessage = null) }
    }

    fun submitNewUrl(urlInput: String) {
        val validUrl = UrlParser.extractFirstUrl(urlInput)
        if (validUrl == null || !UrlParser.isValidUrl(validUrl)) {
            _uiState.update { it.copy(errorMessage = "نشانی اینترنتی وارد شده معتبر نیست.") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isAddDialogOpen = false) }
            val result = repository.processAndSummarizeUrl(validUrl)
            if (result.isFailure) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "خطا در ثبت و پردازش لینک: ${result.exceptionOrNull()?.localizedMessage}"
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false, errorMessage = null) }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    companion object {
        fun provideFactory(repository: KnowledgeRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return InboxViewModel(repository) as T
                }
            }
        }
    }
}
