package com.example.domain.util

import java.util.regex.Pattern

/**
 * ابزار استخراج و اعتبارسنجی لینک‌ها از متن‌های دریافتی اشتراک‌گذاری اندروید (Android Share)
 */
object UrlParser {
    private val URL_PATTERN: Pattern = Pattern.compile(
        "https?://[a-zA-Z0-9\\-._~:/?#\\[\\]@!$&'()*+,;=%]+",
        Pattern.CASE_INSENSITIVE
    )

    /**
     * استخراج اولین URL معتبر از متن دریافتی (مثلاً متن همراه با لینک در تلگرام یا توییتر)
     */
    fun extractFirstUrl(text: String?): String? {
        if (text.isNullOrBlank()) return null
        val matcher = URL_PATTERN.matcher(text)
        if (matcher.find()) {
            return matcher.group().trim()
        }
        return if (text.trim().startsWith("http://") || text.trim().startsWith("https://")) {
            text.trim()
        } else {
            null
        }
    }

    /**
     * بررسی معتبر بودن لینک
     */
    fun isValidUrl(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        val trimmed = url.trim()
        return (trimmed.startsWith("http://") || trimmed.startsWith("https://")) && trimmed.length > 10
    }

    /**
     * استخراج ID ویدیو یوتیوب در صورت امکان جهت دریافت thumbnail
     */
    fun extractYouTubeVideoId(url: String): String? {
        val trimmed = url.trim()
        val regex = ".*(?:youtu\\.be/|v/|u/\\w/|embed/|watch\\?v=)([^#&?]*).*".toRegex()
        val matchResult = regex.find(trimmed)
        val videoId = matchResult?.groups?.get(1)?.value
        return if (videoId != null && videoId.length == 11) videoId else null
    }

    /**
     * ساخت آدرس تصویر شاخص ویدیوی یوتیوب
     */
    fun getYouTubeThumbnailUrl(videoId: String): String {
        return "https://img.youtube.com/vi/$videoId/hqdefault.jpg"
    }
}
