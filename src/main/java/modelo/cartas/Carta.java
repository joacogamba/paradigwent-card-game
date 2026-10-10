package modelo.cartas;

import modelo.partida.ContextoJugada;

public abstract class Carta {
    private final String id;
    private final String nombre;
    private final Faccion faccion;

    public Carta(String id, String nombre, Faccion faccion) {
        this.id = id;
        this.nombre = nombre;
        this.faccion = faccion;
    }

    public String getId() { return id; }

    public String getNombre() {
        return nombre;
    }

    public Faccion getFaccion() {
        return faccion;
    }

    public abstract void jugar(ContextoJugada contexto);

    public void validarJugada(ContextoJugada contexto) {}
}