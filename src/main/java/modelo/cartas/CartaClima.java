package modelo.cartas;

import modelo.efectos.clima.EfectoClima;
import modelo.partida.ContextoJugada;

public class CartaClima extends Carta {
    private final EfectoClima efecto;

    public CartaClima(String id, String nombre, Faccion faccion, EfectoClima efecto) {
        super(id, nombre, faccion);
        validarDatoObligatorio(efecto, "El efecto de clima");
        this.efecto = efecto;
    }

    @Override
    public String getDescripcion() {
        return "Clima: " + efecto.getDescripcion();
    }

    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        return efecto.modificarFuerza(tipoLinea, fuerzaOriginal);
    }

    @Override
    public void jugar(ContextoJugada contexto) {
        efecto.aplicar(contexto, this);
    }
}
