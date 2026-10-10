package modelo.cartas;

import modelo.partida.ContextoJugada;
import modelo.efectos.Efecto;
import modelo.jugador.Jugador;
import java.util.List;

public class CartaEfecto extends Carta {
    private final Efecto efecto;

    public CartaEfecto(String id, String nombre, Faccion faccion, Efecto efecto) {
        super(id, nombre, faccion);
        this.efecto = efecto;
    }

    @Override
    public void validarJugada(ContextoJugada contexto) {
        efecto.validar(contexto);
    }

    @Override
    public void jugar(ContextoJugada contexto) {
        efecto.aplicar(contexto);

        Jugador jugador = contexto.getJugador();
        jugador.descartarCartas(List.of(this));
    }
}
