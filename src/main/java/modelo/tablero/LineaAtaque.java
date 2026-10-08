package modelo.tablero;

import modelo.cartas.CartaClima;
import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;

import java.util.ArrayList;
import java.util.List;

public class LineaAtaque {
    private final TipoAtaque tipo;
    private final List<CartaCriatura> criaturas;

    public LineaAtaque(TipoAtaque tipo) {
        this.tipo = tipo;
        this.criaturas = new ArrayList<>();
    }

    public void agregarCriatura(CartaCriatura criatura) {
        if (criatura.getTipoAtaque() != tipo) {
            throw new IllegalArgumentException("La criatura no pertenece a esta linea de ataque");
        }
        criaturas.add(criatura);
    }

    public CartaCriatura eliminarCriatura(CartaCriatura criatura) {
        if (!criaturas.contains(criatura)) {
            throw new IllegalArgumentException("La criatura no se encuentra en esta linea de ataque");
        }
        criaturas.remove(criatura);
        return criatura;
    }

    public List<CartaCriatura> retirarTodas() {
        List<CartaCriatura> retiradas = new ArrayList<>(criaturas);
        criaturas.clear();
        return retiradas;
    }

    public int calcularFuerza(CartaClima clima) {
        int fuerzaTotal = 0;

        for (CartaCriatura criatura : criaturas) {
            int fuerza = criatura.getFuerza();

            if (clima != null) {
                fuerza = clima.modificarFuerza(tipo, fuerza);
            }
            fuerzaTotal += fuerza;
        }
        return fuerzaTotal;
    }

    public TipoAtaque getTipo() {
        return tipo;
    }

    public CartaCriatura sacarCriatura(CartaCriatura criatura) {
        if (!criaturas.remove(criatura)) {
            throw new IllegalArgumentException("La criatura no se encuentra en esta linea");
        }
        return criatura;
    }

    public boolean contieneCriatura(CartaCriatura criatura) {
        return criaturas.contains(criatura);
    }

    public void duplicarFuerza() {
        for (CartaCriatura criatura : criaturas) {
            criatura.duplicarFuerza();
        }
    }
}
