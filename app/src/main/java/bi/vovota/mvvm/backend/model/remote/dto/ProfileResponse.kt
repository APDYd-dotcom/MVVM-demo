package bi.vovota.mvvm.backend.data.remote.dto

import bi.vovota.mvvm.backend.model.User
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponse(
    val id: Int,
    val user: User
)