package modelo.efectos.clima;

import modelo.cartas.CartaClima;
import modelo.cartas.TipoAtaque;
import modelo.partida.ContextoJugada;

public interface EfectoClima {
    String getDescripcion();

    default void aplicar(ContextoJugada contexto, CartaClima carta) {
        contexto.getTablero().jugarClima(carta, contexto.getJugador());
    }

    int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal);
}