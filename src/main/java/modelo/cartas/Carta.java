package modelo.cartas;

import modelo.efectos.ContextoJugada;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

public abstract class Carta {
    private final String nombre;
    private final Faccion faccion;

    public Carta(String nombre, Faccion faccion) {
        this.nombre = nombre;
        this.faccion = faccion;
    }

    public String getNombre() {
        return nombre;
    }

    public Faccion getFaccion() {
        return faccion;
    }

    public abstract void jugar(ContextoJugada contexto);
}
