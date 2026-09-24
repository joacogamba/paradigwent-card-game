package modelo.efectos;

import modelo.jugador.Jugador;

public class RobarCartas implements Efecto {
    @Override
    public void aplicar(Jugador jugador) {
        jugador.tomarCarta();
    }
}