package com.example.newsapp.data.api

import com.example.newsapp.data.model.News
import retrofit2.http.GET

interface NewsApiService {
    @GET("news")
    suspend fun getNews(): List<News>
}
