package modelo.partida;

import modelo.jugador.Jugador;

import java.util.Random;

public class Ronda {

    private final Jugador jugador;
    private final Jugador computadora;

    private Jugador jugadorActual;

    private boolean pasoJugador;
    private boolean pasoComputadora;

    public Ronda(Jugador jugador, Jugador computadora) {
        this.jugador = jugador;
        this.computadora = computadora;

        this.pasoJugador = false;
        this.pasoComputadora = false;

        definirJugadorQueEmpieza();
    }

    private void definirJugadorQueEmpieza() {
        Random random = new Random();

        if (random.nextBoolean()) {
            jugadorActual = jugador;
        } else {
            jugadorActual = computadora;
        }
    }

    public Jugador getJugadorActual() {
        return jugadorActual;
    }

    public void cambiarTurno() {
        if (jugadorActual == jugador) {
            if (!pasoComputadora) {
                jugadorActual = computadora;
            }
        } else {
            if (!pasoJugador) {
                jugadorActual = jugador;
            }
        }
    }

    public void pasar(Jugador player) {
        if (player == jugador) {
            pasoJugador = true;
        } else if (player == computadora) {
            pasoComputadora = true;
        } else {
            throw new IllegalArgumentException("El jugador no pertenece a esta ronda");
        }
    }

    public boolean terminoRonda() {
        return pasoComputadora && pasoJugador;
    }

    public boolean paso(Jugador player) {
        if (player == jugador) {
            return pasoJugador;
        } else if (player == computadora) {
            return pasoComputadora;
        }
        throw new IllegalArgumentException("El jugador no pertenece a esta ronda");
    }
}