package com.example.domain.model

/**
 * نوع منبع محتوا (Source Type)
 */
enum class SourceType(val titleFa: String, val identifier: String) {
    YOUTUBE(titleFa = "یوتیوب", identifier = "youtube"),
    X_TWITTER(titleFa = "ایکس (توییتر)", identifier = "x"),
    TELEGRAM(titleFa = "تلگرام", identifier = "telegram"),
    WEB(titleFa = "وب‌سایت", identifier = "web");

    companion object {
        fun detectFromUrl(url: String): SourceType {
            val lower = url.lowercase().trim()
            return when {
                lower.contains("youtube.com") || lower.contains("youtu.be") -> YOUTUBE
                lower.contains("twitter.com") || lower.contains("x.com") -> X_TWITTER
                lower.contains("t.me") || lower.contains("telegram.me") -> TELEGRAM
                else -> WEB
            }
        }
    }
}
