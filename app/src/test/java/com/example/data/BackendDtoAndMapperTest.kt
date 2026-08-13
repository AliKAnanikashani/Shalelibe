package com.example.data.remote

import com.example.data.mapper.KnowledgeMapper
import com.example.data.remote.model.KnowledgePayloadDto
import com.example.data.remote.model.ProcessUrlRequest
import com.example.data.remote.model.ProcessUrlResponse
import com.example.data.remote.model.ProcessingStatus
import com.example.domain.model.ReadingValue
import com.example.domain.model.SourceType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

/**
 * تست‌های پذیرش ارتباطات و تبدیل مدل‌های Backend REST API (ماژول ۳)
 */
class BackendDtoAndMapperTest {

    @Test
    fun testProcessUrlRequestCreation() {
        val request = ProcessUrlRequest(url = "https://youtu.be/dQw4w9WgXcQ")
        assertEquals("https://youtu.be/dQw4w9WgXcQ", request.url)
        assertNotNull(request.clientTimestamp)
    }

    @Test
    fun testProcessUrlResponseAndDomainMapping() {
        val dto = KnowledgePayloadDto(
            title = "تحلیل عمیق یادگیری تقویتی در سال ۲۰۲۶",
            summaryParagraphs = listOf(
                "این مقاله به بررسی پیشرفت‌های اخیر در ادغام مدل‌های استنتاجی با یادگیری تقویتی می‌پردازد.",
                "نتایج نشان می‌دهد که سرعت حل مسائل ریاضی و منطقی بیش از سه برابر شده است."
            ),
            keyPoints = listOf(
                "کاهش ۹۰ درصدی خطای محاسباتی",
                "بهبود قابلیت بازبینی خودکار فرضیه‌ها",
                "سازگاری کامل با پردازنده‌های لبه‌ای"
            ),
            coreIdea = "استدلال چندمرحله‌ای نیازمند بازخورد آنی در حین تولید متن است.",
            readingValue = "high",
            sourceType = "youtube",
            thumbnailUrl = "https://img.youtube.com/vi/test/hqdefault.jpg"
        )

        val response = ProcessUrlResponse(
            jobId = "job-100",
            url = "https://youtu.be/test",
            status = ProcessingStatus.COMPLETED,
            knowledge = dto
        )

        assertEquals("job-100", response.jobId)
        assertEquals(ProcessingStatus.COMPLETED, response.status)

        // Test Mapper to Domain
        val domainItem = KnowledgeMapper.toDomain(
            id = "test-domain-id",
            originalUrl = response.url,
            dto = response.knowledge!!
        )

        assertEquals("test-domain-id", domainItem.id)
        assertEquals(SourceType.YOUTUBE, domainItem.sourceType)
        assertEquals(ReadingValue.HIGH, domainItem.readingValue)
        assertEquals(2, domainItem.summaryParagraphs.size)
        assertEquals(3, domainItem.keyPoints.size)
        assertEquals("استدلال چندمرحله‌ای نیازمند بازخورد آنی در حین تولید متن است.", domainItem.coreIdea)
    }
}
