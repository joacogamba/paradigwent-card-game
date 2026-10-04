package modelo.efectos;

import modelo.partida.ContextoJugada;

public class RobarCartas implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCarta();
    }
}
