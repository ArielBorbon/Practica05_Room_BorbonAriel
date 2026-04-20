package borbon.ariel.practica05_room_borbonariel.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemon_table")
data class PokemonEntity(
 @PrimaryKey(autoGenerate = true) val id: Int = 0,
 val nombre: String,
 val numero: String,
 val tipo: String,
 val nivel: Int = 1
)