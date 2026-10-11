package controlador;

import modelo.cartas.Carta;
import modelo.cartas.CartaCriatura;
import modelo.jugador.Jugador;
import modelo.partida.Partida;
import modelo.partida.TipoObjetivo;
import modelo.tablero.LineaAtaque;
import java.util.List;

public final class SeleccionObjetivo {
    private final Carta carta;
    private final Jugador jugador;

    public SeleccionObjetivo(Carta carta, Jugador jugador) {
        this.carta = carta;
        this.jugador = jugador;
    }

    public Carta getCarta() {
        return carta;
    }

    public TipoObjetivo getTipoObjetivo() {
        return carta.getTipoObjetivo();
    }

    public boolean permiteObjetivo(Jugador propietario) {
        return carta.permiteObjetivo(jugador, propietario);
    }

    public void seleccionarCriatura(Partida partida, CartaCriatura criatura, Jugador propietario) {
        if (getTipoObjetivo() != TipoObjetivo.CRIATURA) {
            throw new IllegalStateException("La selección pendiente no requiere una criatura");
        }
        partida.jugarCarta(jugador, carta, criatura, propietario);
    }

    public List<Carta> verCartasDescarte() {
        return jugador.verCartasDescarte();
    }

    public void seleccionarLinea(Partida partida, LineaAtaque linea, Jugador propietario) {
        if (getTipoObjetivo() != TipoObjetivo.LINEA) {
            throw new IllegalStateException("La selección pendiente no requiere una línea");
        }
        partida.jugarCarta(jugador, carta, propietario, linea);
    }

    public void seleccionarCartaDescarte(Partida partida, Carta cartaObjetivo) {
        if (getTipoObjetivo() != TipoObjetivo.CARTA_DESCARTE) {
            throw new IllegalStateException("La selección pendiente no requiere una carta del descarte");
        }
        partida.jugarCarta(jugador, carta, cartaObjetivo);
    }
}
