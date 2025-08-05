package bi.vovota.mvvm.backend.model.repo

import bi.vovota.mvvm.backend.model.remote.ApiService
import bi.vovota.mvvm.backend.model.remote.dto.AuthLogin
import bi.vovota.mvvm.backend.model.remote.dto.AuthRegister
import bi.vovota.mvvm.backend.model.remote.dto.AuthResponse

class AuthRepositoryImpl( private val api: ApiService) : AuthRepo {

    override suspend fun register(request: AuthRegister): Result<Unit> {
        return try {
            api.register(request)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun login(request: AuthLogin): Result<AuthResponse> {
        return try {
            val response = api.login(request)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}