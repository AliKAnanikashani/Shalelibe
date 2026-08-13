package com.example.ui.detail

import com.example.data.repository.KnowledgeRepositoryImpl
import com.example.domain.model.KnowledgeItem
import com.example.domain.model.ReadingValue
import com.example.domain.model.SourceType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * تست‌های پذیرش ماژول ۶ (Detail View & Interactions)
 */
@OptIn(ExperimentalCoroutinesApi::class)
class DetailViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: KnowledgeRepositoryImpl
    private lateinit var viewModel: DetailViewModel

    private val testItem = KnowledgeItem(
        id = "test-detail-1",
        originalUrl = "https://youtu.be/sample",
        sourceType = SourceType.YOUTUBE,
        title = "تحلیل عمیق یادگیری ماشین",
        summaryParagraphs = listOf("پاراگراف ۱", "پاراگراف ۲"),
        keyPoints = listOf("نکته ۱", "نکته ۲", "نکته ۳"),
        coreIdea = "ایده اصلی برای تست",
        readingValue = ReadingValue.HIGH,
        timestamp = 1000L,
        isRead = false,
        isFavorite = false
    )

    @Before
    fun setup() = runTest {
        Dispatchers.setMain(testDispatcher)
        repository = KnowledgeRepositoryImpl()
        repository.saveItem(testItem)
        viewModel = DetailViewModel(testItem.id, repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testInitialLoadSuccess() = runTest {
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertTrue(state is DetailUiState.Success)
        val success = state as DetailUiState.Success
        assertEquals("تحلیل عمیق یادگیری ماشین", success.item.title)
        assertFalse(success.item.isRead)
        assertFalse(success.item.isFavorite)
    }

    @Test
    fun testToggleFavorite() = runTest {
        advanceUntilIdle()
        viewModel.toggleFavorite()
        advanceUntilIdle()

        val state = viewModel.uiState.value as DetailUiState.Success
        assertTrue(state.item.isFavorite)
        assertEquals(true, repository.getItemById(testItem.id)?.isFavorite)
    }

    @Test
    fun testToggleReadStatus() = runTest {
        advanceUntilIdle()
        viewModel.toggleReadStatus()
        advanceUntilIdle()

        val state = viewModel.uiState.value as DetailUiState.Success
        assertTrue(state.item.isRead)
        assertEquals(true, repository.getItemById(testItem.id)?.isRead)
    }

    @Test
    fun testDeleteItem() = runTest {
        advanceUntilIdle()
        var onDeletedCalled = false
        viewModel.deleteCurrentItem { onDeletedCalled = true }
        advanceUntilIdle()

        assertTrue(onDeletedCalled)
        assertNull(repository.getItemById(testItem.id))
    }
}
