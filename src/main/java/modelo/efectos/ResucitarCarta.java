package modelo.efectos;

import modelo.cartas.Carta;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class ResucitarCarta implements Efecto {
    @Override
    public String getDescripcion() {
        return "Resucitar carta. Devuelve una carta de tu descarte a tu mano.";
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.CARTA_DESCARTE;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        Carta carta = contexto.getCartaDescarteObjetivo();

        if (!contexto.getJugador().tieneCartaEnDescarte(carta)) {
            throw new IllegalArgumentException("La carta no se encuentra en el descarte");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCartaDescarte(contexto.getCartaDescarteObjetivo());
    }
}
