package modelo.cartas;

import modelo.efectos.ContextoJugada;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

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

    @Override
    public void jugar(ContextoJugada contexto) {
        Tablero tablero = contexto.getTablero();
        Jugador jugador = contexto.getJugador();
        tablero.jugarCriatura(jugador, this);
    }

    public void duplicarFuerza() {
        fuerza *= 2;
    }
}