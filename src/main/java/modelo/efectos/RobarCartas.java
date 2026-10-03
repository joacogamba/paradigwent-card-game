package modelo.efectos;

import modelo.jugador.Jugador;

public class RobarCartas implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        Jugador jugador = contexto.getJugador();
        jugador.tomarCarta();
    }
}
