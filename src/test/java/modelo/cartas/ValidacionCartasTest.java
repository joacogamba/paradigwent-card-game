package modelo.cartas;

import modelo.efectos.RobarCartas;
import modelo.efectos.clima.Escarcha;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidacionCartasTest {
    @Test
    void rechazaDatosComunesNulosOVacios() {
        for (String texto : new String[]{null, "", "  \t"}) {
            assertThrows(IllegalArgumentException.class, () -> new CartaCriatura(texto, "Criatura",
                    Faccion.REINOS_DEL_NORTE, 4, TipoAtaque.CUERPO_A_CUERPO));
            assertThrows(IllegalArgumentException.class, () -> new CartaCriatura("RN001", texto,
                    Faccion.REINOS_DEL_NORTE, 4, TipoAtaque.CUERPO_A_CUERPO));
        }
        assertThrows(IllegalArgumentException.class, () -> new CartaCriatura("RN001", "Criatura",
                null, 4, TipoAtaque.CUERPO_A_CUERPO));
    }

    @Test
    void rechazaAtaqueNuloEnCriaturasNormalesYEspeciales() {
        assertThrows(IllegalArgumentException.class, () -> new CartaCriatura("RN001", "Criatura",
                Faccion.REINOS_DEL_NORTE, 4, null));
        assertThrows(IllegalArgumentException.class, () -> new CartaCriaturaEspecial("RN025", "Especial",
                Faccion.REINOS_DEL_NORTE, 4, null, new RobarCartas()));
    }

    @Test
    void rechazaHabilidadesYEfectosNulos() {
        assertThrows(IllegalArgumentException.class, () -> new CartaCriaturaEspecial("RN025", "Especial",
                Faccion.REINOS_DEL_NORTE, 4, TipoAtaque.DISTANCIA, null));
        assertThrows(IllegalArgumentException.class, () -> new CartaEfecto("RN026", "Efecto",
                Faccion.REINOS_DEL_NORTE, null));
        assertThrows(IllegalArgumentException.class, () -> new CartaClima("RN028", "Clima",
                Faccion.REINOS_DEL_NORTE, null));
    }

    @Test
    void aceptaLasDefinicionesActualesDeLosTresMazos() {
        modelo.carga.CargadorMazos cargador = new modelo.carga.CargadorMazos();
        for (String archivo : new String[]{"reinos_del_norte.json", "monstruos.json", "nilfgaard.json"}) {
            assertEquals(30, cargador.cargarMazo(archivo).cantidadCartas());
        }
        assertDoesNotThrow(() -> new CartaClima("RN028", "Escarcha", Faccion.REINOS_DEL_NORTE, new Escarcha()));
    }
}
