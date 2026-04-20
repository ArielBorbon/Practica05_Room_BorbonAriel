package borbon.ariel.practica05_room_borbonariel.data

import kotlinx.coroutines.flow.Flow

class PokemonRepository(private val pokemonDao: PokemonDao) {

    fun getAllFiltered(busqueda: String, filtroTipo: String?, nivelMinimo: Int): Flow<List<PokemonEntity>> {
        return pokemonDao.getAllFiltered(busqueda, filtroTipo, nivelMinimo)
    }

    suspend fun add(pokemon: PokemonEntity) {
        pokemonDao.add(pokemon)
    }

    suspend fun delete(pokemon: PokemonEntity) {
        pokemonDao.delete(pokemon)
    }

    suspend fun update(pokemon: PokemonEntity) {
        pokemonDao.update(pokemon)
    }
}