package modelo.efectos;

import modelo.cartas.CartaCriatura;
import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

import java.util.List;

public class EliminarCarta implements Efecto {
    @Override
    public String getDescripcion() {
        return "Eliminar carta. Retira una criatura rival del tablero y la envia al descarte.";
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.CRIATURA;
    }

    @Override
    public boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return jugador != null && propietario != null && jugador != propietario;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo();
        Jugador jugadorObjetivo = contexto.getJugadorObjetivo();

        if (jugadorObjetivo == null) {
            throw new IllegalStateException("La jugada no tiene un jugador objetivo");
        }

        if (!permiteObjetivo(contexto.getJugador(), jugadorObjetivo)) {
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
