package borbon.ariel.practica05_room_borbonariel.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import borbon.ariel.practica05_room_borbonariel.screens.BolsaScreen
import borbon.ariel.practica05_room_borbonariel.screens.CapturarScreen
import borbon.ariel.practica05_room_borbonariel.screens.HomeScreen
import borbon.ariel.practica05_room_borbonariel.screens.LoginScreen
import borbon.ariel.practica05_room_borbonariel.viewModel.AuthViewModel
import borbon.ariel.practica05_room_borbonariel.viewModel.PokemonViewModel

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel,
    pokemonViewModel: PokemonViewModel
) {
    val navController = rememberNavController()

    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()
    val userName by authViewModel.userName.collectAsState()

    LaunchedEffect(key1 = isLoggedIn) {
        if (!isLoggedIn) {
            navController.navigate(Screen.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        } else {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) Screen.Home.route else Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(viewModel = authViewModel)
        }

        composable(Screen.Home.route) {
            HomeScreen(
                nombreUsuario = userName,
                onLogout = { authViewModel.logout() },
                onBolsaClick = { navController.navigate(Screen.Bolsa.route) },
                onCapturarClick = { navController.navigate(Screen.Capturar.route) }
            )
        }

        composable(Screen.Bolsa.route) {
            BolsaScreen(viewModel = pokemonViewModel)
        }

        composable(Screen.Capturar.route) {
            CapturarScreen(
                viewModel = pokemonViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }

}


sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object Bolsa : Screen("bolsa")
    object Capturar : Screen("capturar")
}


