package modelo.efectos;

import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class DuplicarFuerzaCriatura implements Efecto {
    @Override
    public String getDescripcion() {
        return "Duplicar fuerza de criatura. Duplica el daño de la criatura propia seleccionada.";
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.CRIATURA;
    }

    @Override
    public boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return jugador != null && jugador == propietario;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo();
        if (!permiteObjetivo(contexto.getJugador(), contexto.getJugadorObjetivo())) {
            throw new IllegalArgumentException("Solo podés duplicar la fuerza de una criatura propia");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getCriaturaObjetivo().duplicarFuerza();
    }
}
