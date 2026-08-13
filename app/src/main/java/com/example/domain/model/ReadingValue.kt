package com.example.domain.model

/**
 * ارزش مطالعه محتوا (Reading Value)
 * کم، متوسط، زیاد
 */
enum class ReadingValue(val titleFa: String, val level: Int) {
    LOW(titleFa = "کم", level = 1),
    MEDIUM(titleFa = "متوسط", level = 2),
    HIGH(titleFa = "زیاد", level = 3);

    companion object {
        fun fromString(value: String?): ReadingValue {
            return when (value?.trim()?.lowercase()) {
                "high", "زیاد", "عالی", "3" -> HIGH
                "medium", "متوسط", "معمولی", "2" -> MEDIUM
                "low", "کم", "پایین", "1" -> LOW
                else -> MEDIUM
            }
        }
    }
}
