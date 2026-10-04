package modelo.efectos.clima;

import modelo.cartas.CartaClima;
import modelo.cartas.TipoAtaque;
import modelo.partida.ContextoJugada;

import java.util.List;

public class Despejado implements EfectoClima {
    @Override
    public void aplicar(ContextoJugada contexto, CartaClima carta) {
        contexto.getTablero().limpiarClima();
        contexto.getJugador().descartarCartas(List.of(carta));
    }

    @Override
    public int modificarFuerza(TipoAtaque tipoLinea, int fuerzaOriginal) {
        return fuerzaOriginal;
    }
}