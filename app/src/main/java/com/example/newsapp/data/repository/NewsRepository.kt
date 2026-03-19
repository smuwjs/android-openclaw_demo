package com.example.newsapp.data.repository

import com.example.newsapp.data.api.RetrofitClient
import com.example.newsapp.data.model.News
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NewsRepository {
    private val apiService = RetrofitClient.newsApiService

    suspend fun getNews(): Result<List<News>> = withContext(Dispatchers.IO) {
        try {
            val posts = apiService.getNews()
            val newsList = posts.map { post ->
                News(
                    id = post.id,
                    title = post.title,
                    summary = post.summary.ifEmpty { post.title.take(50) },
                    time = post.time.ifEmpty { "2024-01-${post.id.toString().padStart(2, '0')}" }
                )
            }
            Result.success(newsList)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
