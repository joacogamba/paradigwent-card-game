package modelo.cartas;

import modelo.partida.ContextoJugada;
import modelo.jugador.Jugador;
import modelo.tablero.Tablero;

public class CartaCriatura extends Carta {
    private int fuerza;
    private final TipoAtaque tipoAtaque;

    public CartaCriatura(String id, String nombre, Faccion faccion, int fuerza, TipoAtaque tipoAtaque) {
        super(id, nombre, faccion);
        validarDatoObligatorio(tipoAtaque, "El tipo de ataque");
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
    public String getDescripcion() {
        String tipo;

        switch (getTipoAtaque()) {
            case CUERPO_A_CUERPO:
                tipo = "Cuerpo a cuerpo";
                break;

            case DISTANCIA:
                tipo = "A distancia";
                break;

            case ASEDIO:
                tipo = "Asedio";
                break;

            default:
                throw new IllegalStateException("Tipo de ataque desconocido");
        }
        return "Facción: " + getFaccion() + "\nTipo de ataque: " + tipo + "\nDaño: " + getFuerza();
    }

    @Override
    public String getDescripcion(CartaClima clima) {
        String descripcion = getDescripcion();

        if (clima != null) {
            int fuerzaConClima = clima.modificarFuerza(getTipoAtaque(), getFuerza());
            descripcion += "\nDaño con clima: " + fuerzaConClima;
        }
        return descripcion;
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
