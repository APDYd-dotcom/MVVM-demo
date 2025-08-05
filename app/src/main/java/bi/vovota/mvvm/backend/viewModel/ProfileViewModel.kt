package bi.vovota.mvvm.backend.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import bi.vovota.mvvm.backend.UiState
import bi.vovota.mvvm.backend.model.remote.dto.ProfileResponse
import bi.vovota.mvvm.backend.model.repo.ProfileRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(private val repo: ProfileRepo): ViewModel() {
    private val _profileUiState = MutableStateFlow<UiState<ProfileResponse>>(UiState.Idle)
    val profileUiState: StateFlow<UiState<ProfileResponse>> = _profileUiState

    fun loadProfile(token: String) {
        viewModelScope.launch {
            _profileUiState.value = UiState.Loading
            val result = repo.getProfile(token)
            result.fold(
                onSuccess = { p ->
                    println("Profile: $p")
                    _profileUiState.value = UiState.Success(p)
                },
                onFailure = { e ->
                    Log.e("ProfileVM error", "Failed to load profile", e)
                    _profileUiState.value = UiState.Error(e.message ?: "Unknown error")
                }
            )
        }
    }
}