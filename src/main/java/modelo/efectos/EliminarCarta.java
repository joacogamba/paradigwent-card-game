package modelo.efectos;

import modelo.cartas.CartaCriatura;
import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

import java.util.List;

public class EliminarCarta implements Efecto {
    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.CRIATURA;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo();
        Jugador jugadorObjetivo = contexto.getJugadorObjetivo();

        if (jugadorObjetivo == null) {
            throw new IllegalStateException("La jugada no tiene un jugador objetivo");
        }

        if (contexto.getJugador() == jugadorObjetivo) {
            throw new IllegalArgumentException("No se puede eliminar una criatura propia");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        Jugador jugadorObjetivo = contexto.getJugadorObjetivo();
        CartaCriatura criaturaObjetivo = contexto.getCriaturaObjetivo();

        CartaCriatura criaturaEliminada = contexto.getTablero().retirarCriatura(jugadorObjetivo, criaturaObjetivo);
        jugadorObjetivo.descartarCartas(List.of(criaturaEliminada));
    }
}
