package Modelo.Jugador;

import Modelo.Carta.Carta;
import Modelo.Carta.Mano;
import Modelo.Carta.Mazo;

public class Jugador {
    final int VIDAS = 3;

    private int vidas;
    private final Mazo mazo;
    private final Mano mano;

    public Jugador(Mazo mazo, Mano mano) {
        this.vidas = VIDAS;
        this.mazo = mazo;
        this.mano = mano;
    }

    public void tomarCarta() {
        mano.agregarCarta(mazo.robarCarta());
    }

    public Carta jugarCarta(Carta carta) {
        return mano.sacarCarta(carta);
    }

    public int verVidas() {
        return vidas;
    }

    public void perderVida() {
        vidas--;
    }

    public boolean sigueEnJuego() {
        return vidas > 0;
    }
}
