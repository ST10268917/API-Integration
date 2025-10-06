package com.aj.api_integration.model


data class CalendarificResponse(
    val response: HolidaysWrapper? = null
)

data class HolidaysWrapper(
    val holidays: List<Holiday> = emptyList()
)

data class Holiday(
    val name: String? = null,
    val description: String? = null,
    val date: HolidayDate? = null
)

data class HolidayDate(
    val iso: String? = null
)