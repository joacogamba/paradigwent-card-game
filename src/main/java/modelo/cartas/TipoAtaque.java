package modelo.cartas;

public enum TipoAtaque {
    CUERPO_A_CUERPO("Cuerpo a cuerpo"),
    DISTANCIA("Distancia"),
    ASEDIO("Asedio");

    private final String nombre;

    TipoAtaque(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
