package borbon.ariel.practica05_room_borbonariel.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDao {

    @Query("""
        SELECT * FROM pokemon_table 
        WHERE (nombre LIKE '%' || :busqueda || '%' OR tipo LIKE '%' || :busqueda || '%')
        AND (:filtroTipo IS NULL OR tipo = :filtroTipo)
        AND nivel >= :nivelMinimo
        ORDER BY numero ASC
    """)
    fun getAllFiltered(busqueda: String, filtroTipo: String?, nivelMinimo: Int): Flow<List<PokemonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun add(pokemon: PokemonEntity)

    @Delete
    suspend fun delete(pokemon: PokemonEntity)

    @Update
    suspend fun update(pokemon: PokemonEntity)
}