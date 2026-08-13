package com.example

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.repository.KnowledgeRepositoryImpl
import com.example.domain.repository.KnowledgeRepository
import com.example.domain.util.UrlParser
import com.example.ui.detail.DetailScreen
import com.example.ui.detail.DetailViewModel
import com.example.ui.inbox.InboxScreen
import com.example.ui.inbox.InboxViewModel
import com.example.ui.theme.KnowledgeInboxTheme

class MainActivity : ComponentActivity() {

    // Repository instance (Single Source of Truth)
    private val knowledgeRepository by lazy { KnowledgeRepositoryImpl() }

    private val inboxViewModel: InboxViewModel by viewModels {
        InboxViewModel.provideFactory(knowledgeRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Handle incoming share intent on cold start
        handleIncomingIntent(intent)

        setContent {
            KnowledgeInboxApp(
                inboxViewModel = inboxViewModel,
                repository = knowledgeRepository
            )
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        // Handle incoming share intent when activity is already running
        handleIncomingIntent(intent)
    }

    /**
     * بررسی و دریافت لینک به اشتراک‌گذاشته شده از سایر اپلیکیشن‌ها (YouTube, X, Telegram, Browsers)
     */
    private fun handleIncomingIntent(intent: Intent?) {
        if (intent == null) return
        val action = intent.action
        val type = intent.type

        if (Intent.ACTION_SEND == action && type != null) {
            val sharedText = intent.getStringExtra(Intent.EXTRA_TEXT)
                ?: intent.getCharSequenceExtra(Intent.EXTRA_TEXT)?.toString()

            if (!sharedText.isNullOrBlank()) {
                val extractedUrl = UrlParser.extractFirstUrl(sharedText)
                if (extractedUrl != null && UrlParser.isValidUrl(extractedUrl)) {
                    inboxViewModel.submitNewUrl(extractedUrl)
                    Toast.makeText(this, getString(R.string.share_received_success), Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, getString(R.string.share_received_invalid), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

@Composable
fun KnowledgeInboxApp(
    inboxViewModel: InboxViewModel,
    repository: KnowledgeRepository
) {
    var activeDetailItemId by remember { mutableStateOf<String?>(null) }

    KnowledgeInboxTheme {
        // Enforce RTL layout for Persian UI across the entire application hierarchy
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Surface(
                modifier = Modifier.fillMaxSize()
            ) {
                if (activeDetailItemId != null) {
                    val detailViewModel: DetailViewModel = viewModel(
                        key = "detail_$activeDetailItemId",
                        factory = DetailViewModel.provideFactory(activeDetailItemId!!, repository)
                    )
                    DetailScreen(
                        viewModel = detailViewModel,
                        onBackClick = { activeDetailItemId = null }
                    )
                } else {
                    InboxScreen(
                        viewModel = inboxViewModel,
                        onNavigateToDetail = { id -> activeDetailItemId = id }
                    )
                }
            }
        }
    }
}
