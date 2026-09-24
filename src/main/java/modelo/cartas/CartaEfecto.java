package modelo.cartas;

import modelo.efectos.Efecto;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

public class CartaEfecto extends Carta {
    private final Efecto efecto;

    public CartaEfecto(String nombre, Faccion faccion, Efecto efecto) {
        super(nombre, faccion);
        this.efecto = efecto;
    }

    @Override
    public void jugar(Tablero tablero, Jugador jugador) {
        efecto.aplicar(jugador);
    }
}