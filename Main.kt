import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kotlinx.coroutines.delay
import androidx.compose.runtime.LaunchedEffect
import recursos.Carta

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Siete y Media") {

        val juego = remember { SieteYMedia() }

        var cartasJugador by remember { mutableStateOf(juego.cartasJugador.toList()) }
        var cartasBanca by remember { mutableStateOf(juego.cartasBanca.toList()) }
        var mensaje by remember { mutableStateOf("Empieza tu turno") }
        var juegoTerminado by remember { mutableStateOf(false) }

        Column(modifier = Modifier.padding(16.dp)) {
            Text("Tus cartas:")
            LazyRow { items(cartasJugador) { carta -> Text("\t$carta") } }
            Text("Valor total: ${juego.valorCartas(cartasJugador)}")
            Spacer(modifier = Modifier.height(16.dp))

            Text("Cartas banca:")
            LazyRow { items(cartasBanca) { carta -> Text("\t$carta") } }
            Text("Valor total: ${if (cartasBanca.isEmpty()) "?" else juego.valorCartas(cartasBanca)}")
            Spacer(modifier = Modifier.height(16.dp))

            Text(mensaje)
            Spacer(modifier = Modifier.height(16.dp))

            Row {
                Button(
                    onClick = {
                        if (!juegoTerminado) {
                            val carta = juego.baraja.darCartas(1).first()
                            juego.cartasJugador.add(carta)
                            cartasJugador = juego.cartasJugador.toList()

                            val valor = juego.valorCartas(cartasJugador)
                            mensaje = "Pediste: $carta"

                            if (valor > 7.5) {
                                mensaje += "\nTe pasaste, gana la banca"
                                juegoTerminado = true
                            }
                        }
                    },
                    enabled = !juegoTerminado
                ) { Text("Pedir carta") }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = {
                        if (!juegoTerminado) {
                            val valorJugador = juego.valorCartas(cartasJugador)
                            while (juego.valorCartas(juego.cartasBanca) < valorJugador) {
                                val carta = juego.baraja.darCartas(1).first()
                                juego.cartasBanca.add(carta)
                            }
                            cartasBanca = juego.cartasBanca.toList()

                            val valorBanca = juego.valorCartas(cartasBanca)
                            mensaje = if (valorJugador > 7.5) {
                                "Jugador se pasó, gana la banca"
                            } else if (valorBanca > 7.5) {
                                "Banca se pasó, ¡ganas tú!"
                            } else if (valorBanca >= valorJugador) {
                                "Gana la banca"
                            } else {
                                "¡Ganas tú!"
                            }

                            juegoTerminado = true
                        }
                    },
                    enabled = !juegoTerminado
                ) { Text("Plantarse") }
            }
        }
    }
}