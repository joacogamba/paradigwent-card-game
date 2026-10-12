package modelo.tablero;

import modelo.cartas.CartaClima;
import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CampoJugador {
    private final Map<TipoAtaque, LineaAtaque> lineas;

    public CampoJugador() {
        lineas = new HashMap<>();

        for (TipoAtaque tipo : TipoAtaque.values()) {
            lineas.put(tipo, new LineaAtaque(tipo));
        }
    }

    public void agregarCriatura(CartaCriatura criatura) {
        LineaAtaque linea = lineas.get(criatura.getTipoAtaque());
        linea.agregarCriatura(criatura);
    }

    public List<CartaCriatura> retirarTodasLasCriaturas() {
        List<CartaCriatura> criaturasRetiradas = new ArrayList<>();

        for (LineaAtaque linea : lineas.values()) {
            criaturasRetiradas.addAll(linea.retirarTodas());
        }
        return criaturasRetiradas;
    }

    public int calcularFuerzaMilitar(CartaClima clima) {
        int fuerzaTotal = 0;

        for (LineaAtaque linea : lineas.values()) {
            fuerzaTotal += linea.calcularFuerza(clima);
        }

        return fuerzaTotal;
    }

    public CartaCriatura retirarCriatura(CartaCriatura criatura) {
        TipoAtaque tipo = criatura.getTipoAtaque();
        LineaAtaque linea = lineas.get(tipo);

        return linea.sacarCriatura(criatura);
    }

    public boolean contieneCriatura(CartaCriatura criatura) {
        return lineas.get(criatura.getTipoAtaque()).contieneCriatura(criatura);
    }

    public boolean contieneLinea(LineaAtaque linea) {
        return lineas.containsValue(linea);
    }

    public LineaAtaque obtenerLinea(TipoAtaque tipo) {
        return lineas.get(tipo);
    }
}