package modelo.partida;

import modelo.cartas.Carta;
import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;
import modelo.efectos.ContextoJugada;
import modelo.jugador.Mano;
import modelo.jugador.Mazo;
import modelo.jugador.Descarte;
import modelo.jugador.Jugador;
import modelo.tablero.LineaAtaque;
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

    private void ejecutarJugada(Jugador jugador, Carta carta, ContextoJugada contexto) {
        validarJugada(jugador);

        jugador.seleccionarCarta(carta);
        carta.jugar(contexto);
        rondaActual.cambiarTurno();
    }

    private void validarJugada(Jugador jugador) {
        Jugador jugadorActual = rondaActual.getJugadorActual();

        if (jugador != jugadorActual) {
            throw new IllegalArgumentException("No es el turno de este jugador");
        }

        if (rondaActual.paso(jugador)) {
            throw new IllegalArgumentException("El jugador ya paso");
        }
    }

    // jugarCarta sin objetivo
    public void jugarCarta(Jugador jugador, Carta carta) {
        ContextoJugada contexto = new ContextoJugada(jugador, tablero);
        ejecutarJugada(jugador, carta, contexto);
    }

    // jugarCarta con criatura objetivo
    public void jugarCarta(Jugador jugador, Carta carta, CartaCriatura criaturaObjetivo, Jugador jugadorObjetivo) {
        if (!tablero.contieneCriatura(jugadorObjetivo, criaturaObjetivo)) {
            throw new IllegalArgumentException(
                    "La criatura objetivo no pertenece al campo de ese jugador"
            );
        }

        ContextoJugada contexto = new ContextoJugada(jugador, tablero, jugadorObjetivo, criaturaObjetivo);
        ejecutarJugada(jugador, carta, contexto);
    }

    // jugarCarta con linea objetivo
    public void jugarCarta(Jugador jugador, Carta carta, Jugador jugadorObjetivo, LineaAtaque lineaObjetivo) {
        if (!tablero.contieneLinea(jugadorObjetivo, lineaObjetivo)) {
            throw new IllegalArgumentException(
                    "La línea objetivo no pertenece al campo de ese jugador"
            );
        }

        ContextoJugada contexto = new ContextoJugada(jugador, tablero, jugadorObjetivo, lineaObjetivo);
        ejecutarJugada(jugador, carta, contexto);
    }

    public void pasar(Jugador jugador) {
        validarJugada(jugador);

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
