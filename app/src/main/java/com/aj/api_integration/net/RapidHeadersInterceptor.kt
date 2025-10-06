package com.aj.api_integration.net

import okhttp3.Interceptor
import okhttp3.Response
import com.aj.api_integration.BuildConfig

class RapidHeadersInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val req = chain.request().newBuilder()
            .addHeader("X-RapidAPI-Key", BuildConfig.RAPIDAPI_KEY)
            .addHeader("X-RapidAPI-Host", BuildConfig.RAPIDAPI_HOST)
            .build()
        return chain.proceed(req)
    }
}