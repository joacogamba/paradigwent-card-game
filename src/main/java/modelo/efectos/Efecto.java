package modelo.efectos;

import modelo.partida.ContextoJugada;

public interface Efecto {
    void aplicar(ContextoJugada contexto);
}