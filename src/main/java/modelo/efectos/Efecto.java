package modelo.efectos;

import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public interface Efecto {
    String getDescripcion();
    TipoObjetivo getTipoObjetivo();

    default boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return false;
    }

    default void validar(ContextoJugada contexto) {}

    void aplicar(ContextoJugada contexto);
}
