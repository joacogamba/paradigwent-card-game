package Modelo.Ronda;

import Modelo.Jugador.Jugador;

public class Turno {

    private Jugador jugadorActual;
    private final Jugador jugador;
    private final Jugador computadora;

    public Turno(Jugador jugador, Jugador computadora, Jugador primero) {
        this.jugador = jugador;
        this.computadora = computadora;
        this.jugadorActual = primero;
    }

    public Jugador jugadorActual() {
        return jugadorActual;
    }

    public void cambiarTurno(Ronda ronda) {
        Jugador siguiente;

        if (jugadorActual == jugador) {
            siguiente = computadora;
        } else {
            siguiente = jugador;
        }

        if (!ronda.paso(siguiente)) {
            jugadorActual = siguiente;
        }
    }
}
