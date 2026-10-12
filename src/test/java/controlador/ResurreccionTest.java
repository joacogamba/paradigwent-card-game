package controlador;

import modelo.cartas.*;
import modelo.efectos.EliminarCarta;
import modelo.efectos.ResucitarCarta;
import modelo.efectos.RobarCartas;
import modelo.efectos.clima.Escarcha;
import modelo.jugador.Jugador;
import modelo.jugador.Mazo;
import modelo.partida.Partida;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ResurreccionTest {
    private Mazo crearMazo() {
        Mazo mazo = new Mazo();
        for (int i = 0; i < 10; i++) {
            mazo.agregarCarta(new CartaEfecto("RN027", "Resurrección", Faccion.REINOS_DEL_NORTE, new ResucitarCarta()));
        }
        return mazo;
    }

    private Partida crearPartida() {
        Partida partida = new Partida();
        partida.iniciarPartida(crearMazo(), crearMazo());
        return partida;
    }

    private Carta criatura() {
        return new CartaCriatura("RN001", "Criatura", Faccion.REINOS_DEL_NORTE, 6, TipoAtaque.CUERPO_A_CUERPO);
    }

    @Test
    void recuperaCualquierTipoALaManoSinJugarloEnElTablero() {
        List<Carta> objetivos = List.of(criatura(),
                new CartaClima("RN028", "Escarcha", Faccion.REINOS_DEL_NORTE, new Escarcha()),
                new CartaEfecto("RN026", "Eliminar", Faccion.REINOS_DEL_NORTE, new EliminarCarta()),
                new CartaCriaturaEspecial("RN025", "Especial", Faccion.REINOS_DEL_NORTE,
                        2, TipoAtaque.DISTANCIA, new RobarCartas()));
        for (Carta objetivo : objetivos) {
            Partida partida = crearPartida();
            Jugador jugador = partida.getJugadorActual();
            Carta carta = jugador.verCartasMano().get(0);
            jugador.descartarCartas(List.of(objetivo));
            SeleccionObjetivo seleccion = new SeleccionObjetivo(carta, jugador);
            assertSame(objetivo, seleccion.verCartasDescarte().get(0));

            seleccion.seleccionarCartaDescarte(partida, objetivo);

            assertTrue(jugador.verCartasMano().stream().anyMatch(c -> c == objetivo));
            assertEquals(10, jugador.cantidadCartasEnMano());
            assertFalse(jugador.tieneCartaEnDescarte(objetivo));
            assertTrue(jugador.tieneCartaEnDescarte(carta));
            assertNotSame(jugador, partida.getJugadorActual());
            assertEquals(0, partida.getTablero().calcularFuerzaTotal(jugador));
            assertNull(partida.getTablero().getCartaClimaActual());
        }
    }

    @Test
    void rechazaElDescarteAjenoSinConsumirCartaNiTurnoYPermiteReintentar() {
        Partida partida = crearPartida();
        Jugador jugador = partida.getJugadorActual();
        Jugador rival = jugador == partida.getJugador1() ? partida.getJugador2() : partida.getJugador1();
        Carta carta = jugador.verCartasMano().get(0);
        Carta ajena = criatura();
        rival.descartarCartas(List.of(ajena));
        SeleccionObjetivo seleccion = new SeleccionObjetivo(carta, jugador);

        assertTrue(seleccion.verCartasDescarte().isEmpty());
        assertThrows(IllegalArgumentException.class, () -> seleccion.seleccionarCartaDescarte(partida, ajena));
        assertSame(jugador, partida.getJugadorActual());
        assertEquals(10, jugador.cantidadCartasEnMano());
        assertTrue(jugador.verCartasMano().contains(carta));
        assertFalse(jugador.tieneCartaEnDescarte(carta));
        assertTrue(rival.tieneCartaEnDescarte(ajena));

        Carta propia = criatura();
        jugador.descartarCartas(List.of(propia));
        seleccion.seleccionarCartaDescarte(partida, propia);
        assertTrue(jugador.verCartasMano().contains(propia));
    }

    @Test
    void laConsultaDelDescarteEsUnaCopiaInmutableConReferenciasReales() {
        Partida partida = crearPartida();
        Jugador jugador = partida.getJugadorActual();
        Carta primera = criatura();
        jugador.descartarCartas(List.of(primera));
        List<Carta> copia = jugador.verCartasDescarte();
        assertSame(primera, copia.get(0));
        assertThrows(UnsupportedOperationException.class, copia::clear);
        jugador.descartarCartas(List.of(criatura()));
        assertEquals(1, copia.size());
        assertEquals(2, jugador.verCartasDescarte().size());
    }
}
