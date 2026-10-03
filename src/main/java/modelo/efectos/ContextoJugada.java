package modelo.efectos;

import modelo.cartas.Carta;
import modelo.cartas.CartaCriatura;
import modelo.jugador.Jugador;
import modelo.tablero.LineaAtaque;
import modelo.tablero.Tablero;

public class ContextoJugada {
    private final Jugador jugador;
    private final Tablero tablero;

    private final Jugador jugadorObjetivo;
    private final CartaCriatura criaturaObjetivo;
    private final LineaAtaque lineaObjetivo;
    private final Carta cartaDescarteObjetivo;

    // Jugada sin objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = null;
        this.criaturaObjetivo = null;
        this.lineaObjetivo = null;
        this.cartaDescarteObjetivo = null;
    }

    // Jugada con criatura objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero, Jugador jugadorObjetivo, CartaCriatura criaturaObjetivo) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = jugadorObjetivo;
        this.criaturaObjetivo = criaturaObjetivo;
        this.lineaObjetivo = null;
        this.cartaDescarteObjetivo = null;
    }

    // Jugada con una linea objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero, Jugador jugadorObjetivo, LineaAtaque lineaObjetivo) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = jugadorObjetivo;
        this.criaturaObjetivo = null;
        this.lineaObjetivo = lineaObjetivo;
        this.cartaDescarteObjetivo = null;
    }

    // Jugada con carta del descarte como objetivo
    public ContextoJugada(Jugador jugador, Tablero tablero, Carta cartaDescarteObjetivo) {
        this.jugador = jugador;
        this.tablero = tablero;

        this.jugadorObjetivo = null;
        this.criaturaObjetivo = null;
        this.lineaObjetivo = null;
        this.cartaDescarteObjetivo = cartaDescarteObjetivo;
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

    public LineaAtaque getLineaObjetivo() {
        if (lineaObjetivo == null) {
            throw new IllegalStateException(
                    "La jugada no tiene una linea objetivo"
            );
        }
        return lineaObjetivo;
    }

    public Carta getCartaDescarteObjetivo() {
        if (cartaDescarteObjetivo == null) {
            throw new IllegalStateException(
                    "La jugada no tiene una carta del descarte como objetivo"
            );
        }

        return cartaDescarteObjetivo;
    }
}
