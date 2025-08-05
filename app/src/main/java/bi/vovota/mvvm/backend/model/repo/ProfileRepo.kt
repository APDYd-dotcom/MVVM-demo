package bi.vovota.mvvm.backend.model.repo

import bi.vovota.mvvm.backend.model.remote.dto.ProfileResponse

interface ProfileRepo {
    suspend fun getProfile(token: String): Result<ProfileResponse>
}