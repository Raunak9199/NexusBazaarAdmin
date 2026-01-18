package com.nexusbihar.neusbazaaradmin.ktor

import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import okio.IOException

suspend fun <T> safeApiCallUtil(block: suspend () -> T): ApiResult<T> {
    return try {
        ApiResult.Success(block())
    } catch (e: RedirectResponseException) {
        ApiResult.Error("Redirect Error: ${e.message}", e.response.status.value)
    } catch (e: SocketTimeoutException) {
        ApiResult.Error("Socket Timeout Error: ${e.message}", 404)
    } catch (e: ConnectTimeoutException) {
        ApiResult.Error("Connect Timeout Error: ${e.message}", 404)
    } catch (e: ServerResponseException) {
        ApiResult.Error("Server Response Error: ${e.message}", e.response.status.value)
    } catch (e: ClientRequestException) {
        ApiResult.Error("Client Request Error: ${e.message}", e.response.status.value)
    } catch (e: HttpRequestTimeoutException) {
        ApiResult.Error("Request Timeout Error: ${e.message}", 404)
    } catch (e: IOException) {
        ApiResult.Error("IO Exception: ${e.message}", 404)
    } catch (e: Exception) {
        ApiResult.Error("Unknown Error: ${e.message}")
    }
}