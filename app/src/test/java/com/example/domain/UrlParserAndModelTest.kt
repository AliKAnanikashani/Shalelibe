package com.example.domain

import com.example.domain.model.KnowledgeItem
import com.example.domain.model.ReadingValue
import com.example.domain.model.SourceType
import com.example.domain.util.UrlParser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Acceptance Tests برای ماژول ۱ (Core Domain & Foundation)
 */
class UrlParserAndModelTest {

    @Test
    fun testUrlExtractionFromSharedText() {
        val sharedText = "Check this interesting video out! https://youtu.be/dQw4w9WgXcQ it was awesome"
        val extracted = UrlParser.extractFirstUrl(sharedText)
        assertEquals("https://youtu.be/dQw4w9WgXcQ", extracted)
    }

    @Test
    fun testSourceTypeDetection() {
        assertEquals(SourceType.YOUTUBE, SourceType.detectFromUrl("https://www.youtube.com/watch?v=12345678901"))
        assertEquals(SourceType.YOUTUBE, SourceType.detectFromUrl("https://youtu.be/12345678901"))
        assertEquals(SourceType.X_TWITTER, SourceType.detectFromUrl("https://x.com/karpathy/status/123456"))
        assertEquals(SourceType.TELEGRAM, SourceType.detectFromUrl("https://t.me/durov/123"))
        assertEquals(SourceType.WEB, SourceType.detectFromUrl("https://blog.google/technology/ai/gemini-update/"))
    }

    @Test
    fun testYouTubeVideoIdExtraction() {
        val videoId = UrlParser.extractYouTubeVideoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ")
        assertEquals("dQw4w9WgXcQ", videoId)
        val thumb = UrlParser.getYouTubeThumbnailUrl(videoId!!)
        assertEquals("https://img.youtube.com/vi/dQw4w9WgXcQ/hqdefault.jpg", thumb)
    }

    @Test
    fun testReadingValueParsing() {
        assertEquals(ReadingValue.HIGH, ReadingValue.fromString("زیاد"))
        assertEquals(ReadingValue.HIGH, ReadingValue.fromString("high"))
        assertEquals(ReadingValue.MEDIUM, ReadingValue.fromString("متوسط"))
        assertEquals(ReadingValue.LOW, ReadingValue.fromString("کم"))
    }

    @Test
    fun testKnowledgeItemCreation() {
        val item = KnowledgeItem(
            id = "test-1",
            originalUrl = "https://youtu.be/dQw4w9WgXcQ",
            sourceType = SourceType.YOUTUBE,
            imageUrl = "https://img.youtube.com/vi/dQw4w9WgXcQ/hqdefault.jpg",
            title = "انقلاب مدل‌های زبانی در سال جدید",
            summaryParagraphs = listOf(
                "پاراگراف اول خلاصه ساده در مورد هوش مصنوعی.",
                "پاراگراف دوم خلاصه در مورد دستاوردهای نوین."
            ),
            keyPoints = listOf(
                "افزایش چشمگیر سرعت استنتاج",
                "کاهش مصرف منابع سخت‌افزاری",
                "پشتیبانی عمیق‌تر از زبان فارسی"
            ),
            coreIdea = "کوچک‌سازی مدل‌ها کلید ورود AI به لبه شبکه و دستگاه‌های روزمره است.",
            readingValue = ReadingValue.HIGH
        )

        assertEquals(2, item.summaryParagraphs.size)
        assertEquals(3, item.keyPoints.size)
        assertEquals(ReadingValue.HIGH, item.readingValue)
        assertTrue(item.fullSummaryText.contains("پاراگراف اول"))
        assertNotNull(item.formattedDate)
    }
}
