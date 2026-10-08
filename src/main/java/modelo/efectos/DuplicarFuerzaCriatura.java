package modelo.efectos;

import modelo.partida.ContextoJugada;

public class DuplicarFuerzaCriatura implements Efecto {
    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo();
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo().duplicarFuerza();
    }
}
