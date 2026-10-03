package modelo.efectos;

public class DuplicarFuerzaLinea implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getLineaObjetivo().duplicarFuerza();
    }
}
