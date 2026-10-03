package modelo.efectos;

public class DuplicarFuerzaCriatura implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo().duplicarFuerza();
    }
}
