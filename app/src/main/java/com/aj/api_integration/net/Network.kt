package com.aj.api_integration.net

import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Network {
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(RapidHeadersInterceptor())
        .addInterceptor(logging)
        .build()

    private val gson = GsonBuilder()
        .serializeNulls()
        .create()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://calendarific.p.rapidapi.com/")
        .addConverterFactory(GsonConverterFactory.create(gson))
        .client(client)
        .build()
}