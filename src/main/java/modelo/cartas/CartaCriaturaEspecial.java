package modelo.cartas;

import modelo.jugador.Jugador;
import modelo.efectos.Efecto;
import modelo.partida.ContextoJugada;
import modelo.partida.TipoObjetivo;

public class CartaCriaturaEspecial extends CartaCriatura {
    private final Efecto habilidad;

    public CartaCriaturaEspecial(String id, String nombre, Faccion faccion, int fuerza, TipoAtaque tipoAtaque, Efecto habilidad) {
        super(id, nombre, faccion, fuerza, tipoAtaque);
        validarDatoObligatorio(habilidad, "La habilidad");
        this.habilidad = habilidad;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + "\nHabilidad especial: " + habilidad.getDescripcion();
    }

    @Override
    public TipoObjetivo getTipoObjetivo() {
        return habilidad.getTipoObjetivo();
    }

    @Override
    public boolean permiteObjetivo(Jugador jugador, Jugador propietario) {
        return habilidad.permiteObjetivo(jugador, propietario);
    }

    @Override
    public void validarJugada(ContextoJugada contexto) {
        habilidad.validar(contexto);
    }

    @Override
    public void jugar(ContextoJugada contexto) {
        super.jugar(contexto);
        habilidad.aplicar(contexto);
    }
}
