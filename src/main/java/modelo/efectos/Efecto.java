package modelo.efectos;

import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public interface Efecto {
    TipoObjetivo getTipoObjetivo();
    default void validar(ContextoJugada contexto) {}
    void aplicar(ContextoJugada contexto);
}
