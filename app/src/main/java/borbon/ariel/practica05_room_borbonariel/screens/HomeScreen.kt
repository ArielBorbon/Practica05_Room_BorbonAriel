package borbon.ariel.practica05_room_borbonariel.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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

@Composable
fun HomeScreen(
    nombreUsuario: String,
    onLogout: () -> Unit,
    onBolsaClick: () -> Unit,
    onCapturarClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "¡Bienvenido, $nombreUsuario!", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onCapturarClick, modifier = Modifier.fillMaxWidth()) {
            Text("Ir a Capturar Pokémon")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onBolsaClick, modifier = Modifier.fillMaxWidth()) {
            Text("Ver mi Bolsa")
        }
        Spacer(modifier = Modifier.height(32.dp))
        TextButton(onClick = onLogout) {
            Text("Cerrar Sesión", color = Color.Red)
        }
    }
}