package borbon.ariel.practica05_room_borbonariel.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import borbon.ariel.practica05_room_borbonariel.viewModel.PokemonViewModel

@Composable
fun CapturarScreen(viewModel: PokemonViewModel, onBack: () -> Unit) {
    val pokemonSalvaje = viewModel.wildPokemon
    val seEscapo = viewModel.pokemonSeEscapo

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (pokemonSalvaje == null) {
            Button(onClick = { viewModel.searchPokemon() }) {
                Text("Buscar en la hierba")
            }
            if (seEscapo) {
                Text("¡El Pokémon se ha escapado!", color = Color.Red, modifier = Modifier.padding(8.dp))
            }
        } else {
            Text("¡Ha aparecido un ${pokemonSalvaje.nombre}!", style = MaterialTheme.typography.headlineSmall)
            Text("Tipo: ${pokemonSalvaje.tipo} | Nivel: ${pokemonSalvaje.nivel}")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.capturePokemon() }) {
                Text("Capturar")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        TextButton(onClick = onBack) { Text("Regresar") }
    }
}