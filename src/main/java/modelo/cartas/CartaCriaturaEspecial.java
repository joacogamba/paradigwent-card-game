package modelo.cartas;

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
    public TipoObjetivo getTipoObjetivo() {
        return habilidad.getTipoObjetivo();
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
