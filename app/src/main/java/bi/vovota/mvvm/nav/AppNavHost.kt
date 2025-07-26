package bi.vovota.mvvm.nav

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import bi.vovota.mvvm.ui.screens.auth.AuthViewModel
import bi.vovota.mvvm.ui.screens.auth.LoginScreen
import bi.vovota.mvvm.ui.screens.auth.RegisterScreen
import bi.vovota.mvvm.ui.screens.home.HomeScreen
import bi.vovota.mvvm.ui.screens.home.ProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    profileViewModel: ProfileViewModel,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {  },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "back")
                    }
                },
                actions = { Icon(Icons.Default.MoreVert, contentDescription = "more") },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 0.dp)
            )
            }
    ) {  innerP->
        NavHost(navController, startDestination = Routes.LOGIN, modifier = Modifier.padding(innerP)) {
            composable(Routes.LOGIN) {
                LoginScreen(
                    authViewModel = authViewModel,
                    onNavigateHome = { navController.navigate(Routes.HOME) },
                    onNavigateToRegister = { navController.navigate(Routes.REGISTER) }
                )
            }
            composable(Routes.REGISTER) {
                RegisterScreen(
                    authViewModel = authViewModel,
                    onNavigateLogin = { navController.popBackStack() }
                )
            }
            composable(Routes.HOME) {
                HomeScreen(authViewModel = authViewModel, profileViewModel = profileViewModel)
            }
        }
    }

}