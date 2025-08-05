package bi.vovota.mvvm.ui.screens

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import bi.vovota.mvvm.backend.viewModel.ProfileViewModel
import bi.vovota.mvvm.backend.model.data.Profile
import bi.vovota.mvvm.backend.UiState
import bi.vovota.mvvm.backend.viewModel.AuthViewModel

@Composable
fun HomeScreen(
    authViewModel: AuthViewModel,
    profileViewModel: ProfileViewModel
) {
    val token by authViewModel.accessToken.collectAsState()
    val profileUiState by profileViewModel.profileUiState.collectAsState()
    val profile = (profileUiState as? UiState.Success<Profile>)?.data

    LaunchedEffect(token) {
        token?.let {
            profileViewModel.loadProfile(it)
            profileViewModel.loadProfile(token.toString())
        }
    }

    when (profileUiState) {
        is UiState.Loading -> CircularProgressIndicator()
        is UiState.Success -> Text(profile?.user?.name ?: "No profile")
        is UiState.Error -> Text("Error loading profile")
        else -> {}
    }
}
