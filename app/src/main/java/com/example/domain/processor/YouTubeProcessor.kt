package com.example.domain.processor

import com.example.domain.model.YouTubeTranscriptResult

/**
 * قرارداد پردازشگر ویدیوی یوتیوب
 * استراتژی دو مرحله‌ای:
 * ۱. تلاش برای دریافت مستقیم Transcript رسمی یا خودکار
 * ۲. در صورت عدم وجود: تبدیل صوت به متن (Speech-to-Text)
 */
interface YouTubeProcessor {

    /**
     * بررسی اینکه آیا URL ورودی متعلق به یوتیوب است
     */
    fun canHandle(url: String): Boolean

    /**
     * استخراج متن کامل ویدیو با استراتژی Transcript First -> Speech-to-Text Fallback
     */
    suspend fun extractTranscript(url: String): Result<YouTubeTranscriptResult>
}
