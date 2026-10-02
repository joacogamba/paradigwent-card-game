package modelo.efectos;

import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;

public class DuplicarFuerzaLinea implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        TipoAtaque tipoLinea = contexto.getLineaObjetivo();
        contexto.getTablero()..duplicarFuerza();
    }
}
