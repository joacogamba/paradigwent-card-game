package modelo.cartas;

import modelo.efectos.clima.EfectoClima;
import modelo.partida.ContextoJugada;

public class CartaClima extends Carta {
    private final EfectoClima efecto;

    public CartaClima(String nombre, Faccion faccion, EfectoClima efecto) {
        super(nombre, faccion);
        this.efecto = efecto;
    }

    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        return efecto.modificarFuerza(tipoLinea, fuerzaOriginal);
    }

    @Override
    public void jugar(ContextoJugada contexto) {
        efecto.aplicar(contexto, this);
    }
}