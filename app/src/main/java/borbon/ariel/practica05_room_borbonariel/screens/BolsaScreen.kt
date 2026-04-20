package borbon.ariel.practica05_room_borbonariel.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import borbon.ariel.practica05_room_borbonariel.data.PokemonEntity
import borbon.ariel.practica05_room_borbonariel.viewModel.PokemonViewModel


@Composable
fun BolsaScreen(viewModel: PokemonViewModel) {
    val listaPokemones by viewModel.pokemonsState.collectAsState()
    val textoBusqueda by viewModel.searchQuery.collectAsState()
    var mostrarDialogoEliminar by remember { mutableStateOf<PokemonEntity?>(null) }
    val nivelMinimo by viewModel.minLevel.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        TextField(
            value = textoBusqueda,
            onValueChange = { viewModel.updateSearchQuery(it) },
            label = { Text("Buscar por nombre o tipo") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Nivel mín: $nivelMinimo")
            Slider(
                value = nivelMinimo.toFloat(),
                onValueChange = { viewModel.updateMinLevel(it.toInt()) },
                valueRange = 1f..100f,
                modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
            )
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = { viewModel.updateTypeFilter(null) }) { Text("Todos") }
            Button(onClick = { viewModel.updateTypeFilter("Fuego") }) { Text("Fuego") }
            Button(onClick = { viewModel.updateTypeFilter("Agua") }) { Text("Agua") }
        }



        LazyColumn(modifier = Modifier.weight(1f)) {
            items(listaPokemones) { pokemon ->
                PokemonCard(
                    pokemon = pokemon,
                    onSubirNivel = { viewModel.levelUpPokemon(pokemon) },
                    onEliminar = { mostrarDialogoEliminar = pokemon }
                )
            }
        }
    }

    mostrarDialogoEliminar?.let { pokemon ->
        AlertDialog(
            onDismissRequest = { mostrarDialogoEliminar = null },
            title = { Text("Liberar Pokémon") },
            text = { Text("¿Estás seguro de que quieres liberar a ${pokemon.nombre}?") },
            confirmButton = {
                Button(onClick = {
                    viewModel.deletePokemon(pokemon)
                    mostrarDialogoEliminar = null
                }) { Text("Confirmar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoEliminar = null }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
fun PokemonCard(pokemon: PokemonEntity, onSubirNivel: () -> Unit, onEliminar: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "${pokemon.numero} - ${pokemon.nombre}", style = MaterialTheme.typography.titleLarge)
                Text(text = "Tipo: ${pokemon.tipo}")
                Text(text = "Nivel: ${pokemon.nivel}", fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = onSubirNivel) {
                Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Subir Nivel")
            }
            IconButton(onClick = onEliminar) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red)
            }
        }
    }
}