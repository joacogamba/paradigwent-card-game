package modelo.cartas;

import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

public class CartaClima extends Carta {
    public CartaClima(String nombre, Faccion faccion) {
        super(nombre, faccion);
    }

    @Override
    public void jugar(Tablero tablero, Jugador jugador) {
        tablero.jugarClima(this);
    }
}