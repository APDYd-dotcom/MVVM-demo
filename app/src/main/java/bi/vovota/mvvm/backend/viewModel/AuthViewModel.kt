package bi.vovota.mvvm.backend.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import bi.vovota.mvvm.backend.UiState
import bi.vovota.mvvm.backend.model.data.TokenManager
import bi.vovota.mvvm.backend.model.remote.dto.AuthLogin
import bi.vovota.mvvm.backend.model.remote.dto.AuthRegister
import bi.vovota.mvvm.backend.model.remote.dto.AuthResponse
import bi.vovota.mvvm.backend.model.repo.AuthRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
  private val repository: AuthRepo,
  private val tokenManager: TokenManager
) : ViewModel() {
    private val _registerUiState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val registerUiState: StateFlow<UiState<Unit>> = _registerUiState

    private val _loginUiState = MutableStateFlow<UiState<AuthResponse>>(UiState.Idle)
    val loginUiState: StateFlow<UiState<AuthResponse>> = _loginUiState

    fun login(request: AuthLogin) {
        viewModelScope.launch {
            _loginUiState.value = UiState.Loading
            val result = repository.login(request)
            result.fold(
                onSuccess = { resp ->
                    tokenManager.saveAccessToken(resp.access)
                    tokenManager.saveRefreshToken(resp.refresh)
                    _loginUiState.value = UiState.Success(resp)
                },
                onFailure = { e ->
                    Log.e("AuthViewModel login error", "Login failed", e)
                    _loginUiState.value = UiState.Error(e.message ?: "Unknown error")
                }
            )
        }
    }

    val accessToken = tokenManager.accessToken.stateIn(
        viewModelScope,
        SharingStarted.Companion.Lazily,
        null
    )

    fun register(name: String, password: String) {
        viewModelScope.launch {
            _registerUiState.value = UiState.Loading
            val result = repository.register(AuthRegister(name, password))
            result.fold(
                onSuccess = { _registerUiState.value = UiState.Success(Unit) },
                onFailure = { _registerUiState.value = UiState.Error(it.message ?: "Unknown error") }
            )
        }
    }

    fun resetLoginState() {
        _loginUiState.value = UiState.Idle
    }

    fun resetRegisterState() {
        _registerUiState.value = UiState.Idle
    }
}