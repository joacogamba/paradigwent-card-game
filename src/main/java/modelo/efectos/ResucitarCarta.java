package modelo.efectos;

import modelo.cartas.Carta;
import modelo.partida.ContextoJugada;

public class ResucitarCarta implements Efecto {
    @Override
    public void validar(ContextoJugada contexto) {
        Carta carta = contexto.getCartaDescarteObjetivo();

        if (!contexto.getJugador().tieneCartaEnDescarte(carta)) {
            throw new IllegalArgumentException("La carta no se encuentra en el descarte");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getJugador().tomarCartaDescarte(
                contexto.getCartaDescarteObjetivo()
        );
    }
}
