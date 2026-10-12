package modelo.partida;

import modelo.cartas.CartaClima;
import modelo.cartas.CartaCriatura;
import modelo.cartas.Faccion;
import modelo.cartas.TipoAtaque;
import modelo.efectos.clima.Escarcha;
import modelo.jugador.Jugador;
import modelo.jugador.Mazo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CicloRondasTest {
    private Mazo crearMazo() {
        Mazo mazo = new Mazo();
        for (int i = 0; i < 10; i++) {
            mazo.agregarCarta(new CartaCriatura("RN001", "Criatura", Faccion.REINOS_DEL_NORTE,
                    4, TipoAtaque.CUERPO_A_CUERPO));
        }
        return mazo;
    }

    private Partida crearPartida() {
        Partida partida = new Partida();
        partida.iniciarPartida(crearMazo(), crearMazo());
        return partida;
    }

    private Jugador rival(Partida partida, Jugador jugador) {
        return jugador == partida.getJugador1() ? partida.getJugador2() : partida.getJugador1();
    }

    private void pasarAmbos(Partida partida) {
        partida.pasar(partida.getJugadorActual());
        partida.pasar(partida.getJugadorActual());
    }

    @Test
    void noPermiteIniciarNiCerrarAntesDeLosDosPases() {
        Partida partida = crearPartida();
        Jugador jugador = partida.getJugadorActual();
        CartaCriatura criatura = (CartaCriatura) jugador.verCartasMano().get(0);
        partida.jugarCarta(jugador, criatura);
        CartaClima clima = new CartaClima("RN028", "Escarcha", Faccion.REINOS_DEL_NORTE, new Escarcha());
        partida.getTablero().jugarClima(clima, jugador);

        for (int pases = 0; pases < 2; pases++) {
            Jugador actual = partida.getJugadorActual();
            assertThrows(IllegalStateException.class, partida::iniciarNuevaRonda);
            assertThrows(IllegalStateException.class, partida::finalizarRonda);
            assertSame(actual, partida.getJugadorActual());
            assertEquals(1, partida.getNumeroRonda());
            assertEquals(3, partida.getJugador1().verVidas());
            assertEquals(3, partida.getJugador2().verVidas());
            assertTrue(partida.getTablero().contieneCriatura(jugador, criatura));
            assertSame(clima, partida.getTablero().getCartaClimaActual());
            assertFalse(jugador.tieneCartaEnDescarte(criatura));
            if (pases == 0) {
                partida.pasar(actual);
            }
        }
    }

    @Test
    void segundoPaseResuelveLimpiaYAvanzaUnaSolaVez() {
        Partida partida = crearPartida();
        Jugador jugador = partida.getJugadorActual();
        Jugador rival = rival(partida, jugador);
        CartaCriatura criatura = (CartaCriatura) jugador.verCartasMano().get(0);
        partida.jugarCarta(jugador, criatura);
        CartaClima clima = new CartaClima("RN028", "Escarcha", Faccion.REINOS_DEL_NORTE, new Escarcha());
        partida.getTablero().jugarClima(clima, jugador);
        pasarAmbos(partida);

        assertEquals(2, partida.getNumeroRonda());
        assertEquals(3, jugador.verVidas());
        assertEquals(2, rival.verVidas());
        assertEquals(0, partida.getTablero().calcularFuerzaTotal(jugador));
        assertEquals(0, partida.getTablero().calcularFuerzaTotal(rival));
        assertNull(partida.getTablero().getCartaClimaActual());
        assertEquals(1, jugador.verCartasDescarte().stream().filter(c -> c == criatura).count());
        assertEquals(1, jugador.verCartasDescarte().stream().filter(c -> c == clima).count());
        Jugador actual = partida.getJugadorActual();
        assertThrows(IllegalStateException.class, partida::finalizarRonda);
        assertThrows(IllegalStateException.class, partida::iniciarNuevaRonda);
        assertSame(actual, partida.getJugadorActual());
        assertEquals(2, partida.getNumeroRonda());
        assertEquals(3, jugador.verVidas());
        assertEquals(2, rival.verVidas());
        assertEquals(2, jugador.verCartasDescarte().size());
        // Los pases de la ronda anterior no impiden jugar en la siguiente.
        partida.jugarCarta(actual, actual.verCartasMano().get(0));
        assertSame(rival(partida, actual), partida.getJugadorActual());
    }

    @Test
    void ganadorPermaneceEstableTrasIntentosDeCerrarOIniciarOtraRonda() {
        for (boolean ganaJugador1 : new boolean[]{true, false}) {
            Partida partida = crearPartida();
            pasarAmbos(partida);
            pasarAmbos(partida);
            Jugador ganador = ganaJugador1 ? partida.getJugador1() : partida.getJugador2();
            Jugador perdedor = rival(partida, ganador);
            if (partida.getJugadorActual() != ganador) {
                partida.pasar(perdedor);
            }
            partida.jugarCarta(ganador, ganador.verCartasMano().get(0));
            if (partida.getJugadorActual() == perdedor) {
                partida.pasar(perdedor);
            }
            partida.pasar(ganador);

            assertTrue(partida.terminoPartida());
            assertSame(ganador, partida.obtenerGanador());
            Jugador actual = partida.getJugadorActual();
            for (int intento = 0; intento < 3; intento++) {
                assertThrows(IllegalStateException.class, partida::finalizarRonda);
                assertThrows(IllegalStateException.class, partida::iniciarNuevaRonda);
                assertThrows(IllegalStateException.class, () -> partida.pasar(actual));
                assertThrows(IllegalStateException.class,
                        () -> partida.jugarCarta(actual, actual.verCartasMano().get(0)));
                assertSame(ganador, partida.obtenerGanador());
                assertEquals(1, ganador.verVidas());
                assertEquals(0, perdedor.verVidas());
                assertEquals(3, partida.getNumeroRonda());
                assertSame(actual, partida.getJugadorActual());
            }
        }
    }

    @Test
    void empateFinalNoDescuentaVidasOtraVezNiIniciaRondas() {
        Partida partida = crearPartida();
        pasarAmbos(partida);
        assertEquals(2, partida.getJugador1().verVidas());
        assertEquals(2, partida.getJugador2().verVidas());
        pasarAmbos(partida);
        pasarAmbos(partida);
        assertTrue(partida.terminoPartida());
        assertNull(partida.obtenerGanador());
        assertThrows(IllegalStateException.class, partida::finalizarRonda);
        assertThrows(IllegalStateException.class, partida::iniciarNuevaRonda);
        assertEquals(0, partida.getJugador1().verVidas());
        assertEquals(0, partida.getJugador2().verVidas());
        assertEquals(3, partida.getNumeroRonda());
        assertNull(partida.obtenerGanador());
    }
}
