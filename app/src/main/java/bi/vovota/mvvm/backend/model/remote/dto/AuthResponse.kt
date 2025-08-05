package bi.vovota.mvvm.backend.model.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val access: String,
    val refresh: String
)