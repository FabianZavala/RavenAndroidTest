package com.example.ravenandroidtest.data.remote

import com.example.ravenandroidtest.data.model.ArticlesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/v1/search_by_date")
    suspend fun searchByDate(
        @Query("query") query: String = "android"
    ): ArticlesResponse
}