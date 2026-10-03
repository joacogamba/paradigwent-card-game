package modelo.efectos;

public class ResucitarCarta implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCartaDescarte(contexto.getCartaDescarteObjetivo());
    }
}
