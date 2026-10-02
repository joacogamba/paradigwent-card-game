package modelo.cartas;

import modelo.efectos.ContextoJugada;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

public class CartaClima extends Carta {
    public CartaClima(String nombre, Faccion faccion) {
        super(nombre, faccion);
    }

    @Override
    public void jugar(ContextoJugada contexto) {
        Tablero tablero = contexto.getTablero();
        tablero.jugarClima(this);
    }
}