package com.example.data.processor

import com.example.domain.model.TranscriptExtractionMethod
import com.example.domain.processor.YouTubeProcessor
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * تست‌های پذیرش ماژول ۴ (YouTube Processor)
 */
class YouTubeProcessorTest {

    private lateinit var processor: YouTubeProcessor

    @Before
    fun setup() {
        processor = YouTubeProcessorImpl()
    }

    @Test
    fun testCanHandleYouTubeUrls() {
        assertTrue(processor.canHandle("https://www.youtube.com/watch?v=dQw4w9WgXcQ"))
        assertTrue(processor.canHandle("https://youtu.be/dQw4w9WgXcQ"))
        assertFalse(processor.canHandle("https://x.com/karpathy/status/123"))
        assertFalse(processor.canHandle("https://t.me/channel/123"))
    }

    @Test
    fun testExtractTranscriptResilience() = runBlocking {
        val result = processor.extractTranscript("https://www.youtube.com/watch?v=dQw4w9WgXcQ")
        assertTrue(result.isSuccess)

        val transcript = result.getOrNull()
        assertNotNull(transcript)
        assertEquals("dQw4w9WgXcQ", transcript!!.videoId)
        assertTrue(transcript.rawTranscriptText.isNotBlank())
        assertTrue(
            transcript.extractionMethod == TranscriptExtractionMethod.OFFICIAL_CAPTION ||
            transcript.extractionMethod == TranscriptExtractionMethod.SPEECH_TO_TEXT_FALLBACK
        )
    }

    @Test
    fun testInvalidUrlFailsGracefully() = runBlocking {
        val result = processor.extractTranscript("https://invalid-url.com")
        assertTrue(result.isFailure)
    }
}
