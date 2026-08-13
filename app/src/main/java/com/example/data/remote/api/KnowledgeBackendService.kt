package com.example.data.remote.api

import com.example.data.remote.model.ProcessUrlRequest
import com.example.data.remote.model.ProcessUrlResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

/**
 * قرارداد REST API برای ارتباط با سرویس Cloud Run Backend
 * بدون افشای هرگونه کلید API در کلاینت
 */
interface KnowledgeBackendService {

    /**
     * ارسال آدرس اینترنتی جهت استخراج، پردازش صوت/متن و خلاصه‌سازی با هوش مصنوعی
     */
    @POST("api/v1/process")
    suspend fun processUrl(
        @Body request: ProcessUrlRequest
    ): Response<ProcessUrlResponse>

    /**
     * استعلام وضعیت پردازش و دریافت نتیجه نهایی
     */
    @GET("api/v1/jobs/{jobId}")
    suspend fun getJobStatus(
        @Path("jobId") jobId: String
    ): Response<ProcessUrlResponse>
}
