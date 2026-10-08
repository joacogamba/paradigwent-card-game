package modelo.efectos;

import modelo.partida.ContextoJugada;

public class DuplicarFuerzaLinea implements Efecto {
    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getLineaObjetivo();
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getLineaObjetivo().duplicarFuerza();
    }
}
