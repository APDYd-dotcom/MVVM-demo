package bi.vovota.mvvm.backend.model.repo

import bi.vovota.mvvm.backend.model.remote.ApiService
import bi.vovota.mvvm.backend.model.remote.dto.ProfileResponse

class ProfileRepoImpl( private val api: ApiService): ProfileRepo {
    override suspend fun getProfile(token: String): Result<ProfileResponse> {
        return try {
            val response = api.getProfile(token)
            Result.success(response[0])
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}