package bi.vovota.mvvm.backend.data.repo

import bi.vovota.mvvm.backend.data.remote.dto.ProfileResponse

interface ProfileRepo {
    suspend fun getProfile(token: String): Result<ProfileResponse>
}