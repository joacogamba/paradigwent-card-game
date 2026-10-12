package modelo.partida;

import modelo.cartas.Carta;
import modelo.cartas.CartaCriatura;
import modelo.jugador.Mano;
import modelo.jugador.Mazo;
import modelo.jugador.Descarte;
import modelo.jugador.Jugador;
import modelo.tablero.LineaAtaque;
import modelo.tablero.Tablero;

import java.util.List;

public class Partida {
    private Jugador jugador1;
    private Jugador jugador2;
    private Tablero tablero;
    private Ronda rondaActual;
    private int numeroRonda;
    private Jugador jugadorRendido;

    public void iniciarPartida(Mazo mazo1, Mazo mazo2) {
        this.jugador1 = new Jugador(mazo1, new Mano(), new Descarte());
        this.jugador2 = new Jugador(mazo2, new Mano(), new Descarte());

        jugador1.prepararManoInicial();
        jugador2.prepararManoInicial();

        this.tablero = new Tablero(jugador1, jugador2);
        this.rondaActual = new Ronda(jugador1, jugador2);
        this.numeroRonda = 1;
        this.jugadorRendido = null;
    }

    public void iniciarNuevaRonda() {
        if (terminoPartida()) {
            throw new IllegalStateException("La partida ya termino");
        }

        if (!rondaActual.terminoRonda()) {
            throw new IllegalStateException("La ronda todavía no terminó");
        }

        rondaActual = new Ronda(jugador1, jugador2);
        numeroRonda++;
    }

    private void ejecutarJugada(Jugador jugador, Carta carta, ContextoJugada contexto) {
        validarJugada(jugador);
        if (carta == null) {
            throw new IllegalArgumentException("La carta no puede ser nula");
        }

        if (!jugador.verCartasMano().contains(carta)) {
            throw new IllegalArgumentException("La carta no esta en la mano");
        }

        carta.validarJugada(contexto);
        jugador.seleccionarCarta(carta);
        carta.jugar(contexto);
        rondaActual.cambiarTurno();
    }

    private void validarJugada(Jugador jugador) {
        if (terminoPartida()) {
            throw new IllegalStateException("La partida ya termino");
        }

        Jugador juagdorActual = rondaActual.getJugadorActual();

        if (jugador != juagdorActual) {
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

    // jugarCarta con carta del descarte objetivo
    public void jugarCarta(Jugador jugador, Carta carta, Carta cartaDescarteObjetivo) {
        ContextoJugada contexto = new ContextoJugada(jugador, tablero, cartaDescarteObjetivo);
        ejecutarJugada(jugador, carta, contexto);
    }

    // jugarCarta con criatura objetivo
    public void jugarCarta(Jugador jugador, Carta carta, CartaCriatura criaturaObjetivo, Jugador jugadorObjetivo) {
        if (criaturaObjetivo == null) {
            throw new IllegalArgumentException("La criatura objetivo no puede ser nula");
        }
        if (!tablero.contieneCriatura(jugadorObjetivo, criaturaObjetivo)) {
            throw new IllegalArgumentException("La criatura objetivo no pertenece al campo de ese jugador");
        }

        ContextoJugada contexto = new ContextoJugada(jugador, tablero, jugadorObjetivo, criaturaObjetivo);
        ejecutarJugada(jugador, carta, contexto);
    }

    // jugarCarta con linea objetivo
    public void jugarCarta(Jugador jugador, Carta carta, Jugador juagdorObjetivo, LineaAtaque lineaObjetivo) {
        if (!tablero.contieneLinea(juagdorObjetivo, lineaObjetivo)) {
            throw new IllegalArgumentException("La línea objetivo no pertenece al campo de ese jugador");
        }

        ContextoJugada contexto = new ContextoJugada(jugador, tablero, juagdorObjetivo, lineaObjetivo);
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
        if (terminoPartida()) {
            throw new IllegalStateException("La partida ya termino");
        }

        if (!rondaActual.terminoRonda()) {
            throw new IllegalStateException("La ronda todavía no terminó");
        }

        resolverGanadorRonda();

        List<CartaCriatura> cartasJugador1 = tablero.retirarCriaturas(jugador1);
        jugador1.descartarCartas(cartasJugador1);

        List<CartaCriatura> cartasJugador2 = tablero.retirarCriaturas(jugador2);
        jugador2.descartarCartas(cartasJugador2);

        tablero.limpiarClima();

        if (!terminoPartida()) {
            iniciarNuevaRonda();
        }
    }

    private void resolverGanadorRonda() {
        int fuerzaTotalJugador1 = tablero.calcularFuerzaTotal(jugador1);
        int fuerzaTotalJugador2 = tablero.calcularFuerzaTotal(jugador2);

        if (fuerzaTotalJugador1 > fuerzaTotalJugador2) {
            jugador2.perderVida();

        } else if (fuerzaTotalJugador1 < fuerzaTotalJugador2) {
            jugador1.perderVida();

        } else {
            jugador1.perderVida();
            jugador2.perderVida();
        }
    }

    public void rendirse(Jugador jugador) {
        validarJugada(jugador);
        jugadorRendido = jugador;
    }

    public boolean terminoPartida() {
        return jugadorRendido != null || !jugador1.sigueEnJuego() || !jugador2.sigueEnJuego();
    }

    public Jugador obtenerGanador() {
        if (jugadorRendido != null) {
            if (jugadorRendido == jugador1) {
                return jugador2;
            } else {
                return jugador1;
            }
        }

        if (jugador1.sigueEnJuego() && !jugador2.sigueEnJuego()) {
            return jugador1;

        } else if (!jugador1.sigueEnJuego() && jugador2.sigueEnJuego()) {
            return jugador2;

        } else {
            return null;
        }
    }

    public int getNumeroRonda() {
        return numeroRonda;
    }

    public Jugador getJugadorActual() {
        return rondaActual.getJugadorActual();
    }

    public Jugador getJugador1() {
        return jugador1;
    }

    public Jugador getJugador2() {
        return jugador2;
    }

    public Tablero getTablero() {
        return tablero;
    }
}
