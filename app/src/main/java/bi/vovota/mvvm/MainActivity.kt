package bi.vovota.mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import bi.vovota.mvvm.ui.nav.AppNavHost
import bi.vovota.mvvm.backend.viewModel.AuthViewModel
import bi.vovota.mvvm.backend.viewModel.ProfileViewModel
import bi.vovota.mvvm.ui.theme.MvvmTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val authViewModel: AuthViewModel = hiltViewModel()
            val profileViewModel:ProfileViewModel = hiltViewModel()

            MvvmTheme {
                AppNavHost(navController, authViewModel, profileViewModel)
            }
        }
    }
}

