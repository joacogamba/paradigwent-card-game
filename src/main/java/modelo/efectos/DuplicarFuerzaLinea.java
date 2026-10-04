package modelo.efectos;

import modelo.partida.ContextoJugada;

public class DuplicarFuerzaLinea implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getLineaObjetivo().duplicarFuerza();
    }
}
