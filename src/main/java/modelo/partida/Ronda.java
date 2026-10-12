package modelo.partida;

import modelo.jugador.Jugador;
import java.util.Random;

public class Ronda {
    private final Jugador jugador1;
    private final Jugador jugador2;

    private Jugador jugadorActual;

    private boolean pasoJugador1;
    private boolean pasoJugador2;

    public Ronda(Jugador jugador1, Jugador jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;

        this.pasoJugador1 = false;
        this.pasoJugador2 = false;

        definirJugadorQueEmpieza();
    }

    private void definirJugadorQueEmpieza() {
        Random random = new Random();

        if (random.nextBoolean()) {
            jugadorActual = jugador1;

        } else {
            jugadorActual = jugador2;
        }
    }

    public Jugador getJugadorActual() {
        return jugadorActual;
    }

    public void cambiarTurno() {
        if (jugadorActual == jugador1) {
            if (!pasoJugador2) {
                jugadorActual = jugador2;
            }

        } else {
            if (!pasoJugador1) {
                jugadorActual = jugador1;
            }
        }
    }

    public void pasar(Jugador player) {
        if (player == jugador1) {
            pasoJugador1 = true;

        } else if (player == jugador2) {
            pasoJugador2 = true;

        } else {
            throw new IllegalArgumentException("El jugador no pertenece a esta ronda");
        }
    }

    public boolean terminoRonda() {
        return pasoJugador2 && pasoJugador1;
    }

    public boolean paso(Jugador player) {
        if (player == jugador1) {
            return pasoJugador1;

        } else if (player == jugador2) {
            return pasoJugador2;

        }
        throw new IllegalArgumentException("El jugador no pertenece a esta ronda");
    }
}
