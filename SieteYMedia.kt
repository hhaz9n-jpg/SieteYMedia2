import recursos.Baraja
import recursos.Carta

class SieteYMedia {

    val baraja = Baraja()
    val cartasJugador = mutableListOf<Carta>()
    val cartasBanca = mutableListOf<Carta>()


    init {
        baraja.barajar()
    }

    fun valorCartas(cartas: List<Carta>): Double =
        cartas.sumOf {
            if (it.numero > 7) 0.5 else it.numero.toDouble()
        }
}