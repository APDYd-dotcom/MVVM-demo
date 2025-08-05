package bi.vovota.mvvm.backend.model.remote.dto

import bi.vovota.mvvm.backend.model.data.User
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponse(
    val id: Int,
    val user: User
)