package Modelo.Ronda;

import Modelo.Jugador.Jugador;

public class Ronda {

    private final Jugador jugador;
    private final Jugador computadora;

    private boolean pasoJugador;
    private boolean pasoComputadora;

    public Ronda(Jugador jugador, Jugador computadora) {
        this.jugador = jugador;
        this.computadora = computadora;

        this.pasoJugador = false;
        this.pasoComputadora = false;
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
