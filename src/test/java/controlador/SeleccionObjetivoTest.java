package controlador;

import modelo.cartas.*;
import modelo.efectos.*;
import modelo.efectos.clima.Escarcha;
import modelo.jugador.Jugador;
import modelo.jugador.Mazo;
import modelo.partida.Partida;
import modelo.partida.TipoObjetivo;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeleccionObjetivoTest {
    private Mazo crearMazo() {
        Mazo mazo = new Mazo();
        for (int i = 0; i < 10; i++) {
            mazo.agregarCarta(new CartaEfecto("RN026", "Eliminar", Faccion.REINOS_DEL_NORTE, new EliminarCarta()));
        }
        return mazo;
    }

    private CartaCriatura crearCriatura() {
        return new CartaCriatura("RN001", "Criatura", Faccion.REINOS_DEL_NORTE, 6, TipoAtaque.CUERPO_A_CUERPO);
    }

    @Test
    void objetivoInvalidoConservaLaJugadaYPermiteSeleccionarDespuesUnRival() {
        Partida partida = new Partida();
        partida.iniciarPartida(crearMazo(), crearMazo());
        Jugador jugador = partida.getJugadorActual();
        Jugador rival = jugador == partida.getJugador1() ? partida.getJugador2() : partida.getJugador1();
        Carta carta = jugador.verCartasMano().get(0);
        CartaCriatura propia = crearCriatura();
        CartaCriatura enemiga = crearCriatura();
        partida.getTablero().jugarCriatura(jugador, propia);
        partida.getTablero().jugarCriatura(rival, enemiga);
        SeleccionObjetivo seleccion = new SeleccionObjetivo(carta, jugador);

        assertSame(carta, seleccion.getCarta());
        assertEquals(TipoObjetivo.CRIATURA, seleccion.getTipoObjetivo());
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class,
                () -> seleccion.seleccionarCriatura(partida, propia, jugador));
        assertEquals("No se puede eliminar una criatura propia", error.getMessage());
        assertSame(jugador, partida.getJugadorActual());
        assertEquals(10, jugador.cantidadCartasEnMano());
        assertTrue(jugador.verCartasMano().contains(carta));
        assertFalse(jugador.tieneCartaEnDescarte(carta));
        assertTrue(partida.getTablero().contieneCriatura(jugador, propia));

        assertThrows(IllegalArgumentException.class,
                () -> seleccion.seleccionarCriatura(partida, enemiga, jugador));
        assertSame(jugador, partida.getJugadorActual());
        assertEquals(10, jugador.cantidadCartasEnMano());

        seleccion.seleccionarCriatura(partida, enemiga, rival);
        assertSame(rival, partida.getJugadorActual());
        assertEquals(9, jugador.cantidadCartasEnMano());
        assertTrue(jugador.tieneCartaEnDescarte(carta));
        assertTrue(rival.tieneCartaEnDescarte(enemiga));
        assertFalse(partida.getTablero().contieneCriatura(rival, enemiga));
        assertTrue(partida.getTablero().contieneCriatura(jugador, propia));
        assertEquals(0, partida.getTablero().calcularFuerzaTotal(rival));
    }

    @Test
    void lasCartasConsultanSuObjetivoSinExponerElEfecto() {
        Efecto[] efectos = {new EliminarCarta(), new DuplicarFuerzaCriatura(),
                new DuplicarFuerzaLinea(), new ResucitarCarta(), new RobarCartas()};
        TipoObjetivo[] tipos = {TipoObjetivo.CRIATURA, TipoObjetivo.CRIATURA,
                TipoObjetivo.LINEA, TipoObjetivo.CARTA_DESCARTE, TipoObjetivo.NINGUNO};
        for (int i = 0; i < efectos.length; i++) {
            Carta efecto = new CartaEfecto("RN026", "Efecto", Faccion.REINOS_DEL_NORTE, efectos[i]);
            Carta especial = new CartaCriaturaEspecial("RN024", "Especial", Faccion.REINOS_DEL_NORTE,
                    4, TipoAtaque.CUERPO_A_CUERPO, efectos[i]);
            assertEquals(tipos[i], efecto.getTipoObjetivo());
            assertEquals(tipos[i], especial.getTipoObjetivo());
        }
        assertEquals(TipoObjetivo.NINGUNO, crearCriatura().getTipoObjetivo());
        assertEquals(TipoObjetivo.NINGUNO,
                new CartaClima("RN028", "Escarcha", Faccion.REINOS_DEL_NORTE, new Escarcha()).getTipoObjetivo());
    }
}
