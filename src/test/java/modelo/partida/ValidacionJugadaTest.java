package modelo.partida;

import modelo.cartas.*;
import modelo.efectos.*;
import modelo.efectos.clima.Escarcha;
import modelo.jugador.Jugador;
import modelo.jugador.Mazo;
import modelo.tablero.LineaAtaque;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidacionJugadaTest {
    private CartaCriatura criatura() {
        return new CartaCriatura("RN001", "Criatura", Faccion.REINOS_DEL_NORTE, 6, TipoAtaque.CUERPO_A_CUERPO);
    }

    private Partida partida(Efecto efecto) {
        Mazo[] mazos = {new Mazo(), new Mazo()};
        for (Mazo mazo : mazos) {
            for (int i = 0; i < 10; i++) {
                mazo.agregarCarta(new CartaCriaturaEspecial("RN024", "Especial", Faccion.REINOS_DEL_NORTE,
                        4, TipoAtaque.CUERPO_A_CUERPO, efecto));
            }
        }
        Partida partida = new Partida();
        partida.iniciarPartida(mazos[0], mazos[1]);
        // Estado poblado: permite detectar borrados, movimientos y cambios de fuerza o clima.
        for (Jugador jugador : List.of(partida.getJugador1(), partida.getJugador2())) {
            partida.getTablero().jugarCriatura(jugador, criatura());
            jugador.descartarCartas(List.of(criatura()));
        }
        partida.getTablero().jugarClima(new CartaClima("RN028", "Escarcha", Faccion.REINOS_DEL_NORTE,
                new Escarcha()), partida.getJugador1());
        return partida;
    }

    private Jugador rival(Partida partida) {
        return partida.getJugadorActual() == partida.getJugador1() ? partida.getJugador2() : partida.getJugador1();
    }

    private void rechazaSinCambios(Partida partida, Executable jugada) {
        Jugador actual = partida.getJugadorActual();
        int ronda = partida.getNumeroRonda();
        CartaClima clima = partida.getTablero().getCartaClimaActual();
        List<List<Carta>> manos = new ArrayList<>();
        List<List<Carta>> descartes = new ArrayList<>();
        List<Integer> vidas = new ArrayList<>();
        List<List<CartaCriatura>> lineas = new ArrayList<>();
        List<Integer> fuerzas = new ArrayList<>();
        List<Jugador> jugadores = List.of(partida.getJugador1(), partida.getJugador2());
        for (Jugador jugador : jugadores) {
            manos.add(jugador.verCartasMano());
            descartes.add(jugador.verCartasDescarte());
            vidas.add(jugador.verVidas());
            for (TipoAtaque tipo : TipoAtaque.values()) {
                List<CartaCriatura> criaturas = partida.getTablero().obtenerLinea(jugador, tipo).verCriaturas();
                lineas.add(criaturas);
                for (CartaCriatura criatura : criaturas) {
                    fuerzas.add(criatura.getFuerza());
                }
            }
        }
        RuntimeException error = assertThrows(RuntimeException.class, jugada);
        assertTrue(error instanceof IllegalArgumentException || error instanceof IllegalStateException);
        assertSame(actual, partida.getJugadorActual());
        assertEquals(ronda, partida.getNumeroRonda());
        assertSame(clima, partida.getTablero().getCartaClimaActual());
        int indiceLinea = 0;
        int indiceFuerza = 0;
        for (int i = 0; i < jugadores.size(); i++) {
            Jugador jugador = jugadores.get(i);
            assertEquals(manos.get(i), jugador.verCartasMano());
            assertEquals(descartes.get(i), jugador.verCartasDescarte());
            assertEquals(vidas.get(i).intValue(), jugador.verVidas());
            for (TipoAtaque tipo : TipoAtaque.values()) {
                List<CartaCriatura> criaturas = partida.getTablero().obtenerLinea(jugador, tipo).verCriaturas();
                assertEquals(lineas.get(indiceLinea++), criaturas);
                for (CartaCriatura criatura : criaturas) {
                    assertEquals(fuerzas.get(indiceFuerza++).intValue(), criatura.getFuerza());
                }
            }
        }
    }

    @Test
    void rechazaCartaNulaAjenaYJugadorFueraDeTurno() {
        Partida partida = partida(new DuplicarFuerzaCriatura());
        Jugador jugador = partida.getJugadorActual();
        Jugador rival = rival(partida);
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, null));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, rival.verCartasMano().get(0)));
        rechazaSinCambios(partida, () -> partida.jugarCarta(rival, rival.verCartasMano().get(0)));
    }

    @Test
    void rechazaObjetivosDeCriaturaAusentesONoPertenecientesAlCampo() {
        Partida partida = partida(new DuplicarFuerzaCriatura());
        Jugador jugador = partida.getJugadorActual();
        Carta carta = jugador.verCartasMano().get(0);
        CartaCriatura propia = partida.getTablero().obtenerLinea(jugador, TipoAtaque.CUERPO_A_CUERPO).verCriaturas().get(0);
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, (CartaCriatura) null, jugador));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, propia, null));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, propia, rival(partida)));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, criatura(), jugador));
    }

    @Test
    void rechazaLineasAusentesYDeOtroCampo() {
        Partida partida = partida(new DuplicarFuerzaLinea());
        Jugador jugador = partida.getJugadorActual();
        Carta carta = jugador.verCartasMano().get(0);
        LineaAtaque linea = partida.getTablero().obtenerLinea(rival(partida), TipoAtaque.ASEDIO);
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, jugador, null));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, jugador, linea));
    }

    @Test
    void rechazaPotenciarObjetivosRivalesSinModificarLaPartida() {
        for (Efecto efecto : List.of(new DuplicarFuerzaCriatura(), new DuplicarFuerzaLinea())) {
            Partida partida = partida(efecto);
            Jugador jugador = partida.getJugadorActual();
            Jugador rival = rival(partida);
            Carta carta = jugador.verCartasMano().get(0);
            LineaAtaque linea = partida.getTablero().obtenerLinea(rival, TipoAtaque.CUERPO_A_CUERPO);
            if (efecto.getTipoObjetivo() == TipoObjetivo.LINEA) {
                rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, rival, linea));
            } else {
                rechazaSinCambios(partida,
                        () -> partida.jugarCarta(jugador, carta, linea.verCriaturas().get(0), rival));
            }
        }
    }

    @Test
    void rechazaResurreccionDeCartaAusenteOAjena() {
        Partida partida = partida(new ResucitarCarta());
        Jugador jugador = partida.getJugadorActual();
        Carta carta = jugador.verCartasMano().get(0);
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, (Carta) null));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, criatura()));
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, rival(partida).verCartasDescarte().get(0)));
    }

    @Test
    void rechazaEliminarCriaturaPropiaAntesDeColocarLaEspecial() {
        Partida partida = partida(new EliminarCarta());
        Jugador jugador = partida.getJugadorActual();
        Carta carta = jugador.verCartasMano().get(0);
        CartaCriatura propia = partida.getTablero().obtenerLinea(jugador, TipoAtaque.CUERPO_A_CUERPO).verCriaturas().get(0);
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, carta, propia, jugador));
    }

    @Test
    void rechazaRoboConMazoVacioAntesDeColocarLaEspecial() {
        Partida partida = partida(new RobarCartas());
        Jugador jugador = partida.getJugadorActual();
        rechazaSinCambios(partida, () -> partida.jugarCarta(jugador, jugador.verCartasMano().get(0)));
    }
}
