package com.example.domain.model

/**
 * روش استخراج متن محتوای یوتیوب
 */
enum class TranscriptExtractionMethod(val titleFa: String) {
    OFFICIAL_CAPTION("زیرنویس رسمی ویدیو"),
    AUTO_GENERATED_CAPTION("زیرنویس خودکار یوتیوب"),
    SPEECH_TO_TEXT_FALLBACK("تبدیل گفتار به متن (Speech-to-Text)"),
    NOT_AVAILABLE("متن در دسترس نیست")
}

/**
 * نتیجه استخراج متن از ویدیوی یوتیوب
 */
data class YouTubeTranscriptResult(
    val videoId: String,
    val videoTitle: String? = null,
    val author: String? = null,
    val durationSeconds: Long = 0,
    val rawTranscriptText: String,
    val extractionMethod: TranscriptExtractionMethod,
    val languageCode: String = "en",
    val isSuccess: Boolean = true,
    val errorMessage: String? = null
)
