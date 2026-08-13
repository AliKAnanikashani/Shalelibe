package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `verify Persian app name string resource`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("صندوق دانش هوشمند", appName)
    }

    @Test
    fun `verify Inbox title string resource`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val inboxTitle = context.getString(R.string.inbox_title)
        assertEquals("صندوق دانش", inboxTitle)
    }
}
