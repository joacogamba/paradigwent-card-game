package controlador;

import modelo.cartas.*;
import modelo.efectos.*;
import modelo.jugador.Jugador;
import modelo.jugador.Mazo;
import modelo.partida.Partida;
import modelo.tablero.LineaAtaque;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CriaturasEspecialesTest {
    private Mazo mazo(Efecto habilidad, int cantidad) {
        Mazo mazo = new Mazo();
        for (int i = 0; i < cantidad; i++) {
            mazo.agregarCarta(new CartaCriaturaEspecial("RN024", "Especial", Faccion.REINOS_DEL_NORTE,
                    4, TipoAtaque.CUERPO_A_CUERPO, habilidad));
        }
        return mazo;
    }

    private Partida partida(Efecto habilidad, int cantidad) {
        Partida partida = new Partida();
        partida.iniciarPartida(mazo(habilidad, cantidad), mazo(habilidad, cantidad));
        return partida;
    }

    private Jugador rival(Partida partida, Jugador jugador) {
        return jugador == partida.getJugador1() ? partida.getJugador2() : partida.getJugador1();
    }

    @Test
    void robarColocaLaCriaturaYTomaCartaSinObjetivo() {
        Partida partida = partida(new RobarCartas(), 11);
        Jugador jugador = partida.getJugadorActual();
        CartaCriatura carta = (CartaCriatura) jugador.verCartasMano().get(0);
        partida.jugarCarta(jugador, carta);
        assertTrue(partida.getTablero().contieneCriatura(jugador, carta));
        assertEquals(10, jugador.cantidadCartasEnMano());
        assertFalse(jugador.verCartasMano().contains(carta));
        assertSame(rival(partida, jugador), partida.getJugadorActual());
    }

    @Test
    void mazoVacioNoConsumeCartaNiTurnoNiColocaLaCriatura() {
        Partida partida = partida(new RobarCartas(), 10);
        Jugador jugador = partida.getJugadorActual();
        CartaCriatura carta = (CartaCriatura) jugador.verCartasMano().get(0);
        assertThrows(IllegalStateException.class, () -> partida.jugarCarta(jugador, carta));
        assertSame(jugador, partida.getJugadorActual());
        assertTrue(jugador.verCartasMano().contains(carta));
        assertFalse(partida.getTablero().contieneCriatura(jugador, carta));
    }

    @Test
    void duplicarCriaturaSoloPermiteObjetivosPropios() {
        for (boolean objetivoPropio : new boolean[]{true, false}) {
            Partida partida = partida(new DuplicarFuerzaCriatura(), 10);
            Jugador jugador = partida.getJugadorActual();
            Jugador propietario = objetivoPropio ? jugador : rival(partida, jugador);
            CartaCriatura objetivo = new CartaCriatura("RN001", "Objetivo", Faccion.REINOS_DEL_NORTE,
                    6, TipoAtaque.ASEDIO);
            partida.getTablero().jugarCriatura(propietario, objetivo);
            CartaCriatura carta = (CartaCriatura) jugador.verCartasMano().get(0);
            SeleccionObjetivo seleccion = new SeleccionObjetivo(carta, jugador);
            assertEquals(objetivoPropio, seleccion.permiteObjetivo(propietario));
            if (!objetivoPropio) {
                assertThrows(IllegalArgumentException.class,
                        () -> seleccion.seleccionarCriatura(partida, objetivo, propietario));
                assertEquals(6, objetivo.getFuerza());
                assertEquals(10, jugador.cantidadCartasEnMano());
                assertSame(jugador, partida.getJugadorActual());
                assertFalse(partida.getTablero().contieneCriatura(jugador, carta));
                continue;
            }
            seleccion.seleccionarCriatura(partida, objetivo, propietario);
            assertEquals(12, objetivo.getFuerza());
            assertEquals(4, carta.getFuerza());
            assertTrue(partida.getTablero().obtenerLinea(jugador, TipoAtaque.CUERPO_A_CUERPO).contieneCriatura(carta));
            assertEquals(9, jugador.cantidadCartasEnMano());
            assertSame(rival(partida, jugador), partida.getJugadorActual());
        }
    }

    @Test
    void soloLasTresLineasPropiasSonSeleccionablesYLaColocacionPrecedeAlEfecto() {
        for (boolean objetivoPropio : new boolean[]{true, false}) {
            for (TipoAtaque tipo : TipoAtaque.values()) {
                Partida partida = partida(new DuplicarFuerzaLinea(), 10);
                Jugador jugador = partida.getJugadorActual();
                Jugador propietario = objetivoPropio ? jugador : rival(partida, jugador);
                CartaCriatura carta = (CartaCriatura) jugador.verCartasMano().get(0);
                LineaAtaque linea = partida.getTablero().obtenerLinea(propietario, tipo);
                assertTrue(linea.verCriaturas().isEmpty());
                SeleccionObjetivo seleccion = new SeleccionObjetivo(carta, jugador);
                assertEquals(objetivoPropio, seleccion.permiteObjetivo(propietario));
                if (!objetivoPropio) {
                    assertThrows(IllegalArgumentException.class,
                            () -> seleccion.seleccionarLinea(partida, linea, propietario));
                    assertEquals(10, jugador.cantidadCartasEnMano());
                    assertSame(jugador, partida.getJugadorActual());
                    assertFalse(partida.getTablero().contieneCriatura(jugador, carta));
                    continue;
                }
                seleccion.seleccionarLinea(partida, linea, propietario);
                assertTrue(partida.getTablero().obtenerLinea(jugador, TipoAtaque.CUERPO_A_CUERPO).contieneCriatura(carta));
                assertEquals(objetivoPropio && tipo == TipoAtaque.CUERPO_A_CUERPO ? 8 : 4, carta.getFuerza());
                assertEquals(9, jugador.cantidadCartasEnMano());
                assertSame(rival(partida, jugador), partida.getJugadorActual());
            }
        }
    }

    @Test
    void propietarioIncorrectoConservaLaSeleccionYPermiteReintentarUnaLineaPoblada() {
        Partida partida = partida(new DuplicarFuerzaLinea(), 10);
        Jugador jugador = partida.getJugadorActual();
        Jugador rival = rival(partida, jugador);
        CartaCriatura carta = (CartaCriatura) jugador.verCartasMano().get(0);
        CartaCriatura objetivo = new CartaCriatura("RN001", "Objetivo", Faccion.REINOS_DEL_NORTE,
                6, TipoAtaque.ASEDIO);
        partida.getTablero().jugarCriatura(jugador, objetivo);
        LineaAtaque linea = partida.getTablero().obtenerLinea(jugador, TipoAtaque.ASEDIO);
        SeleccionObjetivo seleccion = new SeleccionObjetivo(carta, jugador);
        assertThrows(IllegalArgumentException.class, () -> seleccion.seleccionarLinea(partida, linea, rival));
        assertSame(jugador, partida.getJugadorActual());
        assertTrue(jugador.verCartasMano().contains(carta));
        assertFalse(partida.getTablero().contieneCriatura(jugador, carta));
        seleccion.seleccionarLinea(partida, linea, jugador);
        assertEquals(12, objetivo.getFuerza());
        assertEquals(4, carta.getFuerza());
    }
}
