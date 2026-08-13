package com.example.domain.repository

import com.example.domain.model.KnowledgeItem
import kotlinx.coroutines.flow.Flow

/**
 * قرارداد لایه داده (Repository Contract) برای مدیریت صندوق دانش
 */
interface KnowledgeRepository {
    /**
     * دریافت زنده لیست تمامی آیتم‌های صندوق دانش به ترتیب جدیدترین
     */
    fun getInboxItems(): Flow<List<KnowledgeItem>>

    /**
     * دریافت جزئیات یک آیتم بر اساس شناسه
     */
    suspend fun getItemById(id: String): KnowledgeItem?

    /**
     * ذخیره یا به‌روزرسانی آیتم دانش
     */
    suspend fun saveItem(item: KnowledgeItem)

    /**
     * حذف یک آیتم از صندوق دانش
     */
    suspend fun deleteItem(id: String)

    /**
     * تغییر وضعیت خوانده شده
     */
    suspend fun toggleReadStatus(id: String, isRead: Boolean)

    /**
     * تغییر وضعیت نشان‌شده / علاقه‌مندی
     */
    suspend fun toggleFavorite(id: String, isFavorite: Boolean)

    /**
     * پردازش و استخراج دانش از لینک (ارسال به بک‌اند / Gemini و تولید خلاصه ساختاریافته)
     */
    suspend fun processAndSummarizeUrl(url: String): Result<KnowledgeItem>
}
