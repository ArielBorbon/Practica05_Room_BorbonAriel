package borbon.ariel.practica05_room_borbonariel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import borbon.ariel.practica05_room_borbonariel.data.DataStoreManager
import borbon.ariel.practica05_room_borbonariel.data.PokemonDatabase
import borbon.ariel.practica05_room_borbonariel.data.PokemonRepository
import borbon.ariel.practica05_room_borbonariel.navigation.AppNavigation
import borbon.ariel.practica05_room_borbonariel.ui.theme.Practica05_Room_BorbonArielTheme
import borbon.ariel.practica05_room_borbonariel.viewModel.AuthViewModel
import borbon.ariel.practica05_room_borbonariel.viewModel.PokemonViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dataStoreManager = DataStoreManager(this)
        val database = PokemonDatabase.getDatabase(this)
        val repository = PokemonRepository(database.pokemonDao())

        val authViewModel: AuthViewModel by viewModels {
            AuthViewModelFactory(dataStoreManager)
        }

        val pokemonViewModel: PokemonViewModel by viewModels {
            PokemonViewModelFactory(repository)
        }

        setContent {
            Practica05_Room_BorbonArielTheme{
                AppNavigation(
                    authViewModel = authViewModel,
                    pokemonViewModel = pokemonViewModel
                )
            }
        }
    }
}



class AuthViewModelFactory(private val dataStoreManager: DataStoreManager) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel(dataStoreManager) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class PokemonViewModelFactory(private val repository: PokemonRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PokemonViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PokemonViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}