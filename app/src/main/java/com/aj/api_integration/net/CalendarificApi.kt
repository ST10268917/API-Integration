package com.aj.api_integration.net

import com.aj.api_integration.BuildConfig
import com.aj.api_integration.model.CalendarificResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface CalendarificApi {
    @GET("holidays")
    fun getHolidays(
        @Query("api_key") apiKey: String = BuildConfig.CALENDARIFIC_API_KEY,
        @Query("country") country: String,
        @Query("year") year: Int
    ): Call<CalendarificResponse>
}