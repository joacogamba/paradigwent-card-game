package Modelo.Carta;

public class CartaCriatura extends Carta {

    private int fuerza;
    private final TipoAtaque tipoAtaque;

    public CartaCriatura(String nombre, Faccion faccion, int fuerza, TipoAtaque tipoAtaque) {
        super(nombre, faccion);
        this.fuerza = fuerza;
        this.tipoAtaque = tipoAtaque;
    }

    public int getFuerza() {
        return fuerza;
    }

    public TipoAtaque getTipoAtaque() {
        return tipoAtaque;
    }
}
