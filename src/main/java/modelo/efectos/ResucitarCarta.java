package modelo.efectos;

import modelo.partida.ContextoJugada;

public class ResucitarCarta implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCartaDescarte(contexto.getCartaDescarteObjetivo());
    }
}
