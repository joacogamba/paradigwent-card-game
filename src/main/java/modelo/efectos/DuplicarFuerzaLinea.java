package modelo.efectos;

import modelo.jugador.Jugador;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class DuplicarFuerzaLinea implements Efecto {
    @Override
    public String getDescripcion() {
        return "Duplicar fuerza de linea. Duplica el daño de todas las criaturas presentes en la línea propia seleccionada.";
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return TipoObjetivo.LINEA;
    }

    @Override
    public boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return jugador != null && jugador == propietario;
    }

    @Override
    public void validar(ContextoJugada contexto) {
        contexto.getLineaObjetivo();
        if (!permiteObjetivo(contexto.getJugador(), contexto.getJugadorObjetivo())) {
            throw new IllegalArgumentException("Solo podes duplicar la fuerza de una linea propia");
        }
    }

    @Override
    public void aplicar(ContextoJugada contexto) {
        contexto.getLineaObjetivo().duplicarFuerza();
    }
}
