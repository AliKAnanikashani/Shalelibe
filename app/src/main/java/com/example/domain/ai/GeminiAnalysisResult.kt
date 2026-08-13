package com.example.domain.ai

import com.example.domain.model.ReadingValue

/**
 * ساختار استاندارد تحلیل محتوا تولید شده توسط Gemini
 * منطبق بر نیازهای هسته پردازش:
 * ۱. خلاصه ۲ پاراگرافی
 * ۲. ۳ نکته کلیدی
 * ۳. ایده اصلی (Core Idea)
 * ۴. ارزش مطالعه (Reading Value: کم، متوسط، زیاد)
 */
data class GeminiAnalysisResult(
    val title: String,
    val summaryParagraphs: List<String>,
    val keyPoints: List<String>,
    val coreIdea: String,
    val readingValue: ReadingValue,
    val isSuccess: Boolean = true,
    val errorMessage: String? = null
)
