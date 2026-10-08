package modelo.efectos;

import modelo.partida.ContextoJugada;

public interface Efecto {
    default void validar(ContextoJugada contexto) {}
    void aplicar(ContextoJugada contexto);
}