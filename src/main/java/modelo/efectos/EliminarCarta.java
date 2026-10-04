package modelo.efectos;

import modelo.cartas.CartaCriatura;
import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;

import java.util.List;

public class EliminarCarta implements Efecto {
    @Override
    public void aplicar(ContextoJugada contexto) {
        Jugador jugador = contexto.getJugador();
        Jugador jugadorObjetivo = contexto.getJugadorObjetivo();

        if (jugador == jugadorObjetivo) {
            throw new IllegalArgumentException("No se puede eliminar una criatura propia");
        }

        CartaCriatura criaturaObjetivo = contexto.getCriaturaObjetivo();
        CartaCriatura criaturaEliminada = contexto.getTablero().retirarCriatura(jugadorObjetivo, criaturaObjetivo);
        jugadorObjetivo.descartarCartas(List.of(criaturaEliminada));
    }
}
