package modelo.efectos;

import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class DuplicarFuerzaLinea implements Efecto {
    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.LINEA;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getLineaObjetivo();
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getLineaObjetivo().duplicarFuerza();
    }
}
