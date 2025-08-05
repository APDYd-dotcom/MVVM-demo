package bi.vovota.mvvm.backend.model.repo

import bi.vovota.mvvm.backend.model.remote.dto.AuthLogin
import bi.vovota.mvvm.backend.model.remote.dto.AuthRegister
import bi.vovota.mvvm.backend.model.remote.dto.AuthResponse

interface AuthRepo {
    suspend fun register(request: AuthRegister): Result<Unit>
    suspend fun login(request: AuthLogin): Result<AuthResponse>
}