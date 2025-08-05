package bi.vovota.mvvm.backend.model.remote

import bi.vovota.mvvm.backend.model.remote.dto.AuthLogin
import bi.vovota.mvvm.backend.model.remote.dto.AuthRegister
import bi.vovota.mvvm.backend.model.remote.dto.AuthResponse
import bi.vovota.mvvm.backend.model.remote.dto.ProfileResponse
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class ApiService(private val client: HttpClient) {
    val baseUrl = "https://air.vovota.bi/api"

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