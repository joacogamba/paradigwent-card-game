package modelo.efectos;

import modelo.partida.ContextoJugada;

public class RobarCartas implements Efecto {
    @Override
    public void validar(ContextoJugada contexto) {
        if (!contexto.getJugador().puedeRobarCarta()) {
            throw new IllegalStateException("No quedan cartas en el mazo");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCarta();
    }
}
