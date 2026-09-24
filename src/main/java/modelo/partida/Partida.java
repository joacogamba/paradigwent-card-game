package modelo.partida;

import modelo.cartas.Carta;
import modelo.cartas.CartaCriatura;
import modelo.jugador.Mano;
import modelo.jugador.Mazo;
import modelo.jugador.Descarte;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

import java.util.List;

public class Partida {
    private Jugador jugador;
    private Jugador computadora;
    private Tablero tablero;
    private Ronda rondaActual;
    private int numeroRonda;

    public void iniciarPartida() {
        this.jugador = new Jugador(new Mazo(), new Mano(), new Descarte());
        this.computadora = new Jugador(new Mazo(), new Mano(), new Descarte());
        this.tablero = new Tablero();
        this.rondaActual = new Ronda(jugador, computadora);
        this.numeroRonda = 1;
    }

    public void iniciarNuevaRonda() {
        rondaActual = new Ronda(jugador, computadora);
        numeroRonda++;
    }

    public void jugarCarta(Jugador jugador, Carta carta) {
        Jugador jugadorActual = rondaActual.getJugadorActual();

        if (jugador != jugadorActual) {
            throw new IllegalArgumentException("No es el turno de este jugador");
        }

        if (rondaActual.paso(jugador)) {
            throw new IllegalArgumentException("El jugador ya paso");
        }

        jugador.seleccionarCarta(carta);
        carta.jugar(tablero, jugador);
        rondaActual.cambiarTurno();
    }

    public void pasar(Jugador jugador) {
        if (jugador != rondaActual.getJugadorActual()) {
            throw new IllegalArgumentException("NO es el turno de este jugador");
        }

        if (rondaActual.paso(jugador)) {
            throw new IllegalArgumentException("Este jugador ya paso");
        }

        rondaActual.pasar(jugador);

        if (rondaActual.terminoRonda()) {
            finalizarRonda();
        } else {
            rondaActual.cambiarTurno();
        }
    }

    public void finalizarRonda() {
        resolverGanadorRonda();

        List<CartaCriatura> cartasJugador = tablero.retirarCriaturas(jugador);
        jugador.descartarCartas(cartasJugador);

        List<CartaCriatura> cartasComputadora = tablero.retirarCriaturas(computadora);
        computadora.descartarCartas(cartasComputadora);

        if (!terminoPartida()) {
            iniciarNuevaRonda();
        }
    }

    public void resolverGanadorRonda() {
        int fuerzaTotalJugador = tablero.calcularFuerzaTotal(jugador);
        int fuerzaTotalComputadora = tablero.calcularFuerzaTotal(computadora);

        if (fuerzaTotalJugador > fuerzaTotalComputadora) {
            computadora.perderVida();

        } else if (fuerzaTotalJugador < fuerzaTotalComputadora) {
            jugador.perderVida();

        } else {
            jugador.perderVida();
            computadora.perderVida();
        }
    }

    public boolean terminoPartida() {
        return !jugador.sigueEnJuego() || !computadora.sigueEnJuego();
    }

    public Jugador obtenerGanador() {
        if (jugador.sigueEnJuego() && !computadora.sigueEnJuego()) {
            return jugador;

        } else if (!jugador.sigueEnJuego() && computadora.sigueEnJuego()) {
            return computadora;

        } else {
            return null;
        }
    }
}