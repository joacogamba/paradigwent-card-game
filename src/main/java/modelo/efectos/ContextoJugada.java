package modelo.efectos;

import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

public class ContextoJugada {
    private final Jugador jugador;
    private final Tablero tablero;

    private final Jugador jugadorObjetivo;
    private final CartaCriatura criaturaObjetivo;
    private final TipoAtaque lineaObjetivo;

    // Jugada sin objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = null;
        this.criaturaObjetivo = null;
        this.lineaObjetivo = null;
    }

    // Jugada con criatura objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero, Jugador jugadorObjetivo, CartaCriatura criaturaObjetivo) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = jugadorObjetivo;
        this.criaturaObjetivo = criaturaObjetivo;
        this.lineaObjetivo = null;
    }

    // Jugada con una linea objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero, Jugador jugadorObjetivo, TipoAtaque lineaObjetivo) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = jugadorObjetivo;
        this.criaturaObjetivo = null;
        this.lineaObjetivo = lineaObjetivo;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public CartaCriatura getCriaturaObjetivo() {
        if (criaturaObjetivo == null) {
            throw new IllegalStateException("La jugada no tiene una criatura objetivo");
        }
        return criaturaObjetivo;
    }

    public Jugador getJugadorObjetivo() {
        return jugadorObjetivo;
    }

    public TipoAtaque getLineaObjetivo() {
        return lineaObjetivo;
    }
}
