package bi.vovota.mvvm.data.remote

import bi.vovota.mvvm.data.remote.dto.AuthLogin
import bi.vovota.mvvm.data.remote.dto.AuthRegister
import bi.vovota.mvvm.data.remote.dto.AuthResponse
import bi.vovota.mvvm.data.remote.dto.ProfileResponse
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class ApiService(private val client: HttpClient) {
    val baseUrl = "https://example.com/api"

    suspend fun register(request: AuthRegister) {
        client.post("$baseUrl/user/") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }
    }

    suspend fun login(request: AuthLogin): AuthResponse {
        return client.post("$baseUrl/login/") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun getProfile(token: String): List<ProfileResponse> {
        return client.get("$baseUrl/profile/") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()
    }
}