package modelo.efectos;

import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class DuplicarFuerzaCriatura implements Efecto {
    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.CRIATURA;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo();
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo().duplicarFuerza();
    }
}
