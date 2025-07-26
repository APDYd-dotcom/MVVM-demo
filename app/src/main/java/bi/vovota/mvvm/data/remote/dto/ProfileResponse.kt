package bi.vovota.mvvm.data.remote.dto

import bi.vovota.mvvm.domain.model.User
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponse(
    val id: Int,
    val user: User
)