package com.example.data.remote.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * مدل درخواست ارسال لینک به سرور جهت پردازش
 */
@JsonClass(generateAdapter = true)
data class ProcessUrlRequest(
    @Json(name = "url") val url: String,
    @Json(name = "clientTimestamp") val clientTimestamp: Long = System.currentTimeMillis()
)

/**
 * وضعیت پردازش در Backend
 */
enum class ProcessingStatus {
    @Json(name = "pending") PENDING,
    @Json(name = "fetching_content") FETCHING_CONTENT,
    @Json(name = "extracting_transcript") EXTRACTING_TRANSCRIPT,
    @Json(name = "speech_to_text") SPEECH_TO_TEXT,
    @Json(name = "gemini_summarizing") GEMINI_SUMMARIZING,
    @Json(name = "completed") COMPLETED,
    @Json(name = "failed") FAILED
}

/**
 * مدل ساختاریافته خلاصه و دانش استخراج‌شده از سرور
 */
@JsonClass(generateAdapter = true)
data class KnowledgePayloadDto(
    @Json(name = "title") val title: String,
    @Json(name = "summaryParagraphs") val summaryParagraphs: List<String>,
    @Json(name = "keyPoints") val keyPoints: List<String>,
    @Json(name = "coreIdea") val coreIdea: String,
    @Json(name = "readingValue") val readingValue: String, // low, medium, high
    @Json(name = "sourceType") val sourceType: String,
    @Json(name = "thumbnailUrl") val thumbnailUrl: String? = null,
    @Json(name = "author") val author: String? = null,
    @Json(name = "estimatedMinutesSaved") val estimatedMinutesSaved: Int? = null
)

/**
 * مدل پاسخ سرور Cloud Run
 */
@JsonClass(generateAdapter = true)
data class ProcessUrlResponse(
    @Json(name = "jobId") val jobId: String,
    @Json(name = "url") val url: String,
    @Json(name = "status") val status: ProcessingStatus,
    @Json(name = "knowledge") val knowledge: KnowledgePayloadDto? = null,
    @Json(name = "errorMessage") val errorMessage: String? = null
)
