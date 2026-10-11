package modelo.tablero;

import modelo.cartas.CartaClima;
import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;
import modelo.jugador.Jugador;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tablero {
    private CartaClima cartaClimaActual;
    private Jugador jugadorClimaActual;
    private final Map<Jugador, CampoJugador> campos;

    public Tablero(Jugador jugador1, Jugador jugador2) {
        this.campos = new HashMap<>();

        campos.put(jugador1, new CampoJugador());
        campos.put(jugador2, new CampoJugador());

        this.cartaClimaActual = null;
        this.jugadorClimaActual = null;
    }

    public List<CartaCriatura> retirarCriaturas(Jugador jugador) {
        CampoJugador campo = campos.get(jugador);
        return campo.retirarTodasLasCriaturas();
    }

    public int calcularFuerzaTotal(Jugador jugador) {
        return obtenerCampo(jugador).calcularFuerzaMilitar(cartaClimaActual);
    }

    public CartaClima getCartaClimaActual() {
        return cartaClimaActual;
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
        return obtenerCampo(jugador).retirarCriatura(criatura);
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

    private CampoJugador obtenerCampo(Jugador jugador) {
        CampoJugador campo = campos.get(jugador);

        if (campo == null) {
            throw new IllegalArgumentException("El jugador no pertenece al tablero");
        }
        return campo;
    }

    public LineaAtaque obtenerLinea(Jugador jugador, TipoAtaque tipo) {
        CampoJugador campo = campos.get(jugador);

        if (campo == null) {
            throw new IllegalArgumentException("El jugador no pertenece al tablero");
        }
        return campo.obtenerLinea(tipo);
    }
}
