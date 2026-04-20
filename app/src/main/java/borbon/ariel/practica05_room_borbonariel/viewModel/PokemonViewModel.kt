package borbon.ariel.practica05_room_borbonariel.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import borbon.ariel.practica05_room_borbonariel.data.PokemonEntity
import borbon.ariel.practica05_room_borbonariel.data.PokemonRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.random.Random

class PokemonViewModel(private val repository: PokemonRepository) : ViewModel() {


    val searchQuery = MutableStateFlow("")
    val typeFilter = MutableStateFlow<String?>(null)
    val minLevel = MutableStateFlow(1)

    @OptIn(ExperimentalCoroutinesApi::class)
    val pokemonsState: StateFlow<List<PokemonEntity>> = combine(
        searchQuery, typeFilter, minLevel
    ) { query, type, level ->
        Triple(query, type, level)
    }.flatMapLatest { (query, type, level) ->
        repository.getAllFiltered(query, type, level)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateSearchQuery(query: String) { searchQuery.value = query }
    fun updateTypeFilter(type: String?) { typeFilter.value = type }
    fun updateMinLevel(level: Int) { minLevel.value = level }

    fun deletePokemon(pokemon: PokemonEntity) {
        viewModelScope.launch { repository.delete(pokemon) }
    }

    fun levelUpPokemon(pokemon: PokemonEntity) {
        if (pokemon.nivel >= 100) return
        if (Random.nextDouble() <= 0.70) {
            viewModelScope.launch {
                repository.update(pokemon.copy(nivel = pokemon.nivel + 1))
            }
        }
    }



    private val availablePokemons = listOf(
        PokemonEntity(nombre = "Pikachu", numero = "025", tipo = "Eléctrico", nivel = 5),
        PokemonEntity(nombre = "Charmander", numero = "004", tipo = "Fuego", nivel = 5),
        PokemonEntity(nombre = "Squirtle", numero = "007", tipo = "Agua", nivel = 5),
        PokemonEntity(nombre = "Bulbasaur", numero = "001", tipo = "Planta", nivel = 5)
    )

    var wildPokemon by mutableStateOf<PokemonEntity?>(null)
        private set

    var pokemonSeEscapo by mutableStateOf(false)
        private set

    fun searchPokemon() {
        wildPokemon = availablePokemons.random()
        pokemonSeEscapo = false
    }

    fun capturePokemon() {
        wildPokemon?.let { pokemon ->
            val success = (1..100).random()
            if (success > 50) {

                viewModelScope.launch {
                    repository.add(pokemon)
                }

                wildPokemon = null
                pokemonSeEscapo = false
            } else {
                pokemonSeEscapo = true
            }
        }
    }
}