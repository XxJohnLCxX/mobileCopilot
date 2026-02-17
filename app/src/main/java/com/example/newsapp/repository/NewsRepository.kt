package com.example.newsapp.repository

import com.example.newsapp.model.Article
import com.example.newsapp.network.NewsApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NewsRepository {
    private val apiKey = "YOUR_API_KEY" // Reemplaza con tu API key de NewsAPI
    private val api: NewsApiService = Retrofit.Builder()
        .baseUrl("https://newsapi.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(NewsApiService::class.java)

    suspend fun getTopHeadlines(): List<Article> {
        val response = api.getTopHeadlines(apiKey = apiKey)
        return response.articles
    }
}
