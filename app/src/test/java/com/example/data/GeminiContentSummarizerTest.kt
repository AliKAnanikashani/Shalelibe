package com.example.data.ai

import com.example.domain.ai.ContentSummarizer
import com.example.domain.model.ReadingValue
import com.example.domain.model.SourceType
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * تست‌های پذیرش ماژول ۵ (Gemini AI Processor & Output Formatting)
 */
class GeminiContentSummarizerTest {

    private lateinit var summarizer: ContentSummarizer

    @Before
    fun setup() {
        summarizer = GeminiContentSummarizerImpl()
    }

    @Test
    fun testYouTubeSummaryStructure() = runBlocking {
        val result = summarizer.analyzeAndSummarize(
            url = "https://www.youtube.com/watch?v=aircAruvnKk",
            sourceType = SourceType.YOUTUBE,
            rawContent = "Sample deep learning transcript discussing neural network quantization on edge devices with speedups.",
            hintTitle = "انقلاب هوش مصنوعی روی موبایل"
        )

        assertTrue(result.isSuccess)
        val analysis = result.getOrNull()
        assertNotNull(analysis)

        // ۱. عنوان فارسی
        assertEquals("انقلاب هوش مصنوعی روی موبایل", analysis!!.title)

        // ۲. دقیقاً ۲ پاراگراف خلاصه
        assertEquals(2, analysis.summaryParagraphs.size)
        assertTrue(analysis.summaryParagraphs[0].isNotBlank())
        assertTrue(analysis.summaryParagraphs[1].isNotBlank())

        // ۳. دقیقاً ۳ نکته کلیدی
        assertEquals(3, analysis.keyPoints.size)

        // ۴. ایده محوری و ارزش مطالعه
        assertTrue(analysis.coreIdea.isNotBlank())
        assertEquals(ReadingValue.HIGH, analysis.readingValue)
    }

    @Test
    fun testTwitterSummaryStructure() = runBlocking {
        val result = summarizer.analyzeAndSummarize(
            url = "https://x.com/user/status/123456",
            sourceType = SourceType.X_TWITTER,
            rawContent = "Short tweet about productivity and reading habits."
        )

        assertTrue(result.isSuccess)
        val analysis = result.getOrNull()
        assertNotNull(analysis)

        assertEquals(2, analysis!!.summaryParagraphs.size)
        assertEquals(3, analysis.keyPoints.size)
        assertTrue(analysis.coreIdea.isNotBlank())
    }
}
