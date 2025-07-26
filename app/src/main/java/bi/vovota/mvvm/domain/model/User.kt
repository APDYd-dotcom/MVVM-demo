package bi.vovota.mvvm.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    @SerialName("full_name") val name: String,
    @SerialName("phone_number") val phone: String
)