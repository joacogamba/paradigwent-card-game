package modelo.cartas;

import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;
import modelo.efectos.Efecto;
import modelo.jugador.Jugador;
import java.util.List;

public class CartaEfecto extends Carta {
    private final Efecto efecto;

    public CartaEfecto(String id, String nombre, Faccion faccion, Efecto efecto) {
        super(id, nombre, faccion);
        validarDatoObligatorio(efecto, "El efecto");
        this.efecto = efecto;
    }

    @Override
    public String getDescripcion() {
        return "Efecto: " + efecto.getDescripcion();
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return efecto.getTipoObjetivo();
    }

    @Override
    public boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return efecto.permiteObjetivo(jugador, propietario);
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
