package modelo.efectos;

import modelo.cartas.CartaCriatura;

public class DuplicarFuerzaCriatura implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getTablero().duplicarFuerzaCriatura(contexto.getJugadorObjetivo(), contexto.getCriaturaObjetivo());
    }
}
