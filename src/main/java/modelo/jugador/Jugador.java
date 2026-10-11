package modelo.jugador;

import modelo.cartas.Carta;

import java.util.List;

public class Jugador {
    final int VIDAS = 3;

    private int vidas;
    private final Mazo mazo;
    private final Mano mano;
    private final Descarte descarte;

    public Jugador(Mazo mazo, Mano mano, Descarte descarte) {
        this.vidas = VIDAS;
        this.mazo = mazo;
        this.mano = mano;
        this.descarte = descarte;
    }

    public void prepararManoInicial() {
        mazo.barajar();

        for (int i = 0; i < 10; i++) {
            tomarCarta();
        }
    }

    public List<Carta> verCartasMano() {
        return mano.getCartas();
    }

    public List<Carta> verCartasDescarte() {
        return descarte.verCartas();
    }

    public int cantidadCartasEnMano() {
        return mano.cantidadCartas();
    }

    public void descartarCartas(List<? extends Carta> cartas) {
        for (Carta carta : cartas) {
            descarte.agregarCarta(carta);
        }
    }

    public void tomarCarta() {
        mano.agregarCarta(mazo.robarCarta());
    }

    public void seleccionarCarta(Carta carta) {
        mano.sacarCarta(carta);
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

    public void tomarCartaDescarte(Carta carta) {
        mano.agregarCarta(descarte.sacarCarta(carta));
    }

    public boolean puedeRobarCarta() {
        return !mazo.estaVacio();
    }

    public boolean tieneCartaEnDescarte(Carta carta) {
        return descarte.contieneCarta(carta);
    }
}
