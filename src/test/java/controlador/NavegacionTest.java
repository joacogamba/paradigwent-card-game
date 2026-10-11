package controlador;

import modelo.cartas.Carta;
import modelo.cartas.TipoAtaque;
import modelo.jugador.Jugador;
import modelo.partida.Partida;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NavegacionTest {
    @Test
    void cadaInicioCreaUnaPartidaIndependienteConMazosYCartasNuevos() {
        Partida anterior = Navegacion.crearPartida();
        List<Carta> cartasAnteriores = todasLasCartas(anterior);
        for (int i = 0; i < 3; i++) {
            anterior.pasar(anterior.getJugadorActual());
            anterior.pasar(anterior.getJugadorActual());
        }
        assertTrue(anterior.terminoPartida());

        Partida nueva = Navegacion.crearPartida();
        assertNotSame(anterior, nueva);
        assertNotSame(anterior.getTablero(), nueva.getTablero());
        assertNotSame(anterior.getJugador1(), nueva.getJugador1());
        assertNotSame(anterior.getJugador2(), nueva.getJugador2());
        assertEquals(1, nueva.getNumeroRonda());
        assertFalse(nueva.terminoPartida());
        assertNull(nueva.getTablero().getCartaClimaActual());
        assertNotEquals(nueva.getJugador1().verCartasMano().get(0).getFaccion(),
                nueva.getJugador2().verCartasMano().get(0).getFaccion());
        for (Jugador jugador : List.of(nueva.getJugador1(), nueva.getJugador2())) {
            assertEquals(3, jugador.verVidas());
            assertEquals(10, jugador.cantidadCartasEnMano());
            assertTrue(jugador.verCartasDescarte().isEmpty());
            for (TipoAtaque tipo : TipoAtaque.values()) {
                assertTrue(nueva.getTablero().obtenerLinea(jugador, tipo).verCriaturas().isEmpty());
            }
        }
        List<Carta> cartasNuevas = todasLasCartas(nueva);
        assertEquals(60, cartasNuevas.size());
        assertTrue(cartasNuevas.stream().noneMatch(cartasAnteriores::contains));
        assertEquals(0, anterior.getJugador1().verVidas());
        assertEquals(0, anterior.getJugador2().verVidas());
    }

    private List<Carta> todasLasCartas(Partida partida) {
        List<Carta> cartas = new ArrayList<>();
        for (Jugador jugador : List.of(partida.getJugador1(), partida.getJugador2())) {
            cartas.addAll(jugador.verCartasMano());
            while (jugador.puedeRobarCarta()) {
                jugador.tomarCarta();
            }
            cartas.addAll(jugador.verCartasMano().subList(10, jugador.cantidadCartasEnMano()));
        }
        return cartas;
    }
}
