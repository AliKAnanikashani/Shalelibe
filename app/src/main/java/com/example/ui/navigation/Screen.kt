package com.example.ui.navigation

/**
 * مسیرهای ناوبری برنامه
 */
sealed class Screen(val route: String) {
    object Inbox : Screen("inbox")
    object Detail : Screen("detail/{itemId}") {
        fun createRoute(itemId: String): String = "detail/$itemId"
    }
}
