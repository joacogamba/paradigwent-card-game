package modelo.tablero;

import modelo.cartas.CartaClima;
import modelo.cartas.CartaCriatura;
import modelo.jugador.Jugador;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tablero {
    private CartaClima cartaClimaActual;
    private Jugador jugadorClimaActual;
    private final Map<Jugador, CampoJugador> campos;

    public Tablero() {
        this.campos = new HashMap<>();
    }

    public void agregarCriatura(Jugador jugador, CartaCriatura criatura) {
        CampoJugador campo = campos.get(jugador);
        campo.agregarCriatura(criatura);
    }

    public List<CartaCriatura> retirarCriaturas(Jugador jugador) {
        CampoJugador campo = campos.get(jugador);
        return campo.retirarTodasLasCriaturas();
    }

    public int calcularFuerzaTotal(Jugador jugador) {
        CampoJugador campo = campos.get(jugador);
        return campo.calcularFuerzaMilitar(cartaClimaActual);
    }

    public void jugarCriatura(Jugador jugador, CartaCriatura criatura) {
        CampoJugador campo = campos.get(jugador);
        campo.agregarCriatura(criatura);
    }

    public void jugarClima(CartaClima nuevoClima, Jugador jugador) {
        if (cartaClimaActual != null) {
            jugadorClimaActual.descartarCartas(List.of(cartaClimaActual));
        }

        cartaClimaActual = nuevoClima;
        jugadorClimaActual = jugador;
    }

    public CartaCriatura retirarCriatura(Jugador jugador, CartaCriatura criatura) {
        CampoJugador campo = campos.get(jugador);
        return campo.retirarCriatura(criatura);
    }

    public boolean contieneCriatura(Jugador jugador, CartaCriatura criatura) {
        CampoJugador campo = campos.get(jugador);

        if (campo == null) {
            return false;
        }
        return campo.contieneCriatura(criatura);
    }

    public boolean contieneLinea(Jugador jugador, LineaAtaque linea) {
        CampoJugador campo = campos.get(jugador);

        if (campo == null) {
            return false;
        }
        return campo.contieneLinea(linea);
    }

    public void limpiarClima() {
        if (cartaClimaActual != null) {
            jugadorClimaActual.descartarCartas(List.of(cartaClimaActual));
        }

        cartaClimaActual = null;
        jugadorClimaActual = null;
    }
}