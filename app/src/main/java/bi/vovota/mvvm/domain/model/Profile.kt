package bi.vovota.mvvm.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Profile(
    val id: Int,
    val user: User
)