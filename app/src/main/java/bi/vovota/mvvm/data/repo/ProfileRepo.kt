package bi.vovota.mvvm.data.repo

import bi.vovota.mvvm.data.remote.dto.ProfileResponse

interface ProfileRepo {
    suspend fun getProfile(token: String): Result<ProfileResponse>
}