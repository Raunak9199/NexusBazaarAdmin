package com.nexusbihar.neusbazaaradmin.ktor

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientProvider {
    private const val BASE_URL = ""

    val client = HttpClient {
        expectSuccess = false
        install(ContentNegotiation){
            json(
                Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                }
            )
        }

        install(Logging){
            level = LogLevel.ALL
            logger = Logger.SIMPLE
        }

        install(HttpTimeout){
            connectTimeoutMillis = 30000
            socketTimeoutMillis = 30000
            requestTimeoutMillis = 30000
        }

        defaultRequest {
            url(BASE_URL)
//            headers {
//                append("Content-Type", "application/json")
//            }
        }
    }
}