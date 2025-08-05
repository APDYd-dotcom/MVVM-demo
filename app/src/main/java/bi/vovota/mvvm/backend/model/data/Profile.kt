package bi.vovota.mvvm.backend.model.data

import kotlinx.serialization.Serializable

@Serializable
data class Profile(
    val id: Int,
    val user: User
)