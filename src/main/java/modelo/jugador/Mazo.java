package modelo.jugador;

import modelo.cartas.Carta;

import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
    private final ArrayList<Carta> cartas;

    public Mazo() {
        this.cartas = new ArrayList<>();
    }

    public void agregarCarta(Carta carta) {
        cartas.add(carta);
    }

    public void barajar() {
        Collections.shuffle(cartas);
    }

    public boolean estaVacio() {
        return cartas.isEmpty();
    }

    public int cantidadCartas() {
        return cartas.size();
    }

    public Carta robarCarta() { // TDA
        if (cartas.isEmpty()) {
            throw new IllegalStateException("No quedan cartas en el mazo");
        }
        return cartas.remove(cartas.size() - 1);
    }
}