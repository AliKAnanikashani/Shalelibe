package com.example

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertIsDisplayed
import com.example.data.repository.KnowledgeRepositoryImpl
import com.example.ui.inbox.InboxScreen
import com.example.ui.inbox.InboxViewModel
import com.example.ui.theme.KnowledgeInboxTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class InboxComposeTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun inboxScreen_displaysFabAndList() {
        val repository = KnowledgeRepositoryImpl()
        val viewModel = InboxViewModel(repository)

        composeTestRule.setContent {
            KnowledgeInboxTheme {
                InboxScreen(viewModel = viewModel)
            }
        }

        composeTestRule.onNodeWithTag("add_link_fab").assertIsDisplayed()
        composeTestRule.onNodeWithTag("inbox_items_list").assertIsDisplayed()
    }
}
