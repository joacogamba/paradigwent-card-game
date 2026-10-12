package modelo.cartas;

import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public abstract class Carta {
    private final String id;
    private final String nombre;
    private final Faccion faccion;

    public Carta(String id, String nombre, Faccion faccion) {
        validarDatoObligatorio(id, "El identificador");
        validarDatoObligatorio(nombre, "El nombre");
        validarDatoObligatorio(faccion, "La facción");

        if (id.isBlank() || nombre.isBlank()) {
            throw new IllegalArgumentException("El identificador y el nombre no pueden estar vacíos");
        }

        this.id = id;
        this.nombre = nombre;
        this.faccion = faccion;
    }

    protected void validarDatoObligatorio(Object dato, String nombreDato) {
        if (dato == null) {
            throw new IllegalArgumentException(nombreDato + " no puede ser nulo");
        }
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Faccion getFaccion() {
        return faccion;
    }

    public String getDescripcion() {
        return "";
    }

    public String getDescripcion(CartaClima clima) {
        return getDescripcion();
    }

    public abstract void jugar(ContextoJugada contexto);

    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.NINGUNO;
    }

    public boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return false;
    }

    public void validarJugada(ContextoJugada contexto) {}
}
