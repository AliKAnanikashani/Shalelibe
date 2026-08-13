package com.example.domain.model

/**
 * مدل داده‌ای اصلی واحد دانش در AI Knowledge Inbox
 *
 * مشخصات خروجی طبق الزامات:
 * - شناسه یکتا
 * - لینک منبع
 * - نوع منبع (یوتیوب، ایکس، تلگرام، وب)
 * - تصویر شاخص
 * - عنوان محتوا
 * - دو پاراگراف خلاصه بسیار ساده (فارسی)
 * - سه نکته مهم کلیدی
 * - مهم‌ترین ایده (The Core Idea)
 * - ارزش مطالعه: کم | متوسط | زیاد
 * - تاریخ پردازش و ثبت
 * - وضعیت خوانده شده / نشان‌شده
 */
data class KnowledgeItem(
    val id: String,
    val originalUrl: String,
    val sourceType: SourceType,
    val imageUrl: String? = null,
    val title: String,
    val summaryParagraphs: List<String>, // دقیقاً دو پاراگراف خلاصه روان فارسی
    val keyPoints: List<String>,         // سه نکته مهم
    val coreIdea: String,                // مهم‌ترین ایده
    val readingValue: ReadingValue,      // ارزش مطالعه: کم، متوسط، زیاد
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val isFavorite: Boolean = false,
    val fullTranscriptOrContent: String? = null
) {
    val fullSummaryText: String
        get() = summaryParagraphs.joinToString("\n\n")

    val formattedDate: String
        get() {
            val sdf = java.text.SimpleDateFormat("yyyy/MM/dd HH:mm", java.util.Locale.getDefault())
            return sdf.format(java.util.Date(timestamp))
        }
}
