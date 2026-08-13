package com.example.domain.ai

import com.example.domain.model.SourceType

/**
 * قرارداد تحلیل‌گر محتوا مبتنی بر Gemini
 */
interface ContentSummarizer {

    /**
     * تحلیل متن خام استخراج‌شده و تولید خروجی ساختاریافته به زبان فارسی
     */
    suspend fun analyzeAndSummarize(
        url: String,
        sourceType: SourceType,
        rawContent: String,
        hintTitle: String? = null
    ): Result<GeminiAnalysisResult>
}
