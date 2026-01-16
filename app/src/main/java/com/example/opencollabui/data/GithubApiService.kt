package com.example.opencollabui.data

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class GithubApiService{
    // Initializing the KTOR Client Android
    val baseUrl = "http://10.209.99.48:8080"
    private val client = HttpClient (Android){
        install(ContentNegotiation){
            json(Json{
                ignoreUnknownKeys = true // prevent crashing if Github sends extra data
                isLenient = true
            })
        }
        // Optional: Increase timeout so it doesn't expire too fast
        install(HttpTimeout){
            requestTimeoutMillis = 15000
            connectTimeoutMillis = 15000
        }
    }

    // Function to fetch data from your KTOR backend
    suspend fun getExploreIssues(): List<GithubIssue>{
        val url = "http://10.209.99.48:8080/explore"    // "http://10.0.2.2:8080/explore"
        return client.get(url).body()
    }
}