package modelo.jugador;

import modelo.cartas.Carta;
import java.util.ArrayList;
import java.util.List;

public class Descarte {
    private final ArrayList<Carta> cartas;

    public Descarte() {
        this.cartas = new ArrayList<>();
    }

    public void agregarCarta(Carta carta) {
        cartas.add(carta);
    }

    public Carta sacarCarta(Carta carta) {
        if (!cartas.remove(carta)) {
            throw new IllegalArgumentException("La carta no se encuentra en el descarte");
        }
        return carta;
    }

    public boolean contieneCarta(Carta carta) {
        return cartas.contains(carta);
    }

    public List<Carta> verCartas() {
        return List.copyOf(cartas);
    }
}
