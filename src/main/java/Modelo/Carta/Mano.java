package Modelo.Carta;

import java.util.ArrayList;
import java.util.List;

public class Mano {
    private final ArrayList<Carta> cartas;

    public Mano() {
        this.cartas = new ArrayList<>();
    }

    public void agregarCarta(Carta carta) {
        cartas.add(carta);
    }

    public Carta sacarCarta(Carta carta) {
        if (!cartas.contains(carta)) {
            throw new IllegalArgumentException("La carta no está en la mano");
        }
        cartas.remove(carta);
        return carta;
    }

    public int cantidadCartas() {
        return cartas.size();
    }

    public boolean estaVacia() {
        return cartas.isEmpty();
    }

    public List<Carta> getCartas() { // para que otra clase no pueda acceder y por ej borrar cartas
        return List.copyOf(cartas);
    }
}
