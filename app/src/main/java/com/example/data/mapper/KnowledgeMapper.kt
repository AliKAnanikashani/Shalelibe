package com.example.data.mapper

import com.example.data.remote.model.KnowledgePayloadDto
import com.example.domain.model.KnowledgeItem
import com.example.domain.model.ReadingValue
import com.example.domain.model.SourceType
import java.util.UUID

/**
 * تبدیل پاسخ سرور به موجودیت‌های Domain
 */
object KnowledgeMapper {

    fun toDomain(
        id: String = UUID.randomUUID().toString(),
        originalUrl: String,
        dto: KnowledgePayloadDto,
        timestamp: Long = System.currentTimeMillis()
    ): KnowledgeItem {
        val detectedSource = SourceType.detectFromUrl(originalUrl)
        return KnowledgeItem(
            id = id,
            originalUrl = originalUrl,
            sourceType = detectedSource,
            imageUrl = dto.thumbnailUrl,
            title = dto.title,
            summaryParagraphs = dto.summaryParagraphs,
            keyPoints = dto.keyPoints,
            coreIdea = dto.coreIdea,
            readingValue = ReadingValue.fromString(dto.readingValue),
            timestamp = timestamp,
            isRead = false,
            isFavorite = false
        )
    }
}
