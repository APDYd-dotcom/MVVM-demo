package bi.vovota.mvvm.data.repo

import bi.vovota.mvvm.data.remote.dto.AuthLogin
import bi.vovota.mvvm.data.remote.dto.AuthRegister
import bi.vovota.mvvm.data.remote.dto.AuthResponse

interface AuthRepo {
    suspend fun register(request: AuthRegister): Result<Unit>
    suspend fun login(request: AuthLogin): Result<AuthResponse>
}