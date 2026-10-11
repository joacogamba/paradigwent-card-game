package modelo.efectos;

import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class RobarCartas implements Efecto {
    @Override
    public String getDescripcion() {
        return "Robar carta. Toma una carta de tu mazo y la agrega a tu mano.";
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.NINGUNO;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        if (!contexto.getJugador().puedeRobarCarta()) {
            throw new IllegalStateException("No quedan cartas en el mazo");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCarta();
    }
}
