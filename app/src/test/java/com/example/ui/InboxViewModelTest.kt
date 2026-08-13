package com.example.ui

import com.example.data.repository.KnowledgeRepositoryImpl
import com.example.domain.model.SourceType
import com.example.ui.inbox.InboxViewModel
import com.example.ui.inbox.SourceFilter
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class InboxViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: KnowledgeRepositoryImpl
    private lateinit var viewModel: InboxViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = KnowledgeRepositoryImpl()
        viewModel = InboxViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testInitialSeedItemsLoaded() = runTest {
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertTrue(state.items.isNotEmpty())
        assertEquals(state.items.size, state.filteredItems.size)
    }

    @Test
    fun testFilterBySourceType() = runTest {
        advanceUntilIdle()
        viewModel.setFilter(SourceFilter.YOUTUBE)
        val state = viewModel.uiState.value
        assertEquals(SourceFilter.YOUTUBE, state.selectedFilter)
        assertTrue(state.filteredItems.all { it.sourceType == SourceType.YOUTUBE })
    }

    @Test
    fun testAddNewValidUrl() = runTest {
        advanceUntilIdle()
        val initialCount = viewModel.uiState.value.items.size
        viewModel.submitNewUrl("https://youtu.be/dQw4w9WgXcQ")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertEquals(initialCount + 1, state.items.size)
    }

    @Test
    fun testInvalidUrlValidation() = runTest {
        advanceUntilIdle()
        viewModel.submitNewUrl("invalid-string-no-protocol")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertNotNull(state.errorMessage)
    }
}
