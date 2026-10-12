package modelo.carga;

import modelo.efectos.*;
import modelo.efectos.clima.*;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class FabricaEfectos {
    private final Map<String, Supplier<Efecto>> efectos;
    private final Map<String, Supplier<EfectoClima>> climas;

    public FabricaEfectos() {
        efectos = new HashMap<>();

        efectos.put("ROBAR_CARTAS", RobarCartas::new);
        efectos.put("ELIMINAR_CARTA", EliminarCarta::new);
        efectos.put("RESUCITAR_CARTA", ResucitarCarta::new);
        efectos.put("DUPLICAR_FUERZA_CRIATURA", DuplicarFuerzaCriatura::new);
        efectos.put("DUPLICAR_FUERZA_LINEA", DuplicarFuerzaLinea::new);

        climas = new HashMap<>();

        climas.put("ESCARCHA", Escarcha::new);
        climas.put("NIEBLA", Niebla::new);
        climas.put("LLUVIA", Lluvia::new);
        climas.put("DESPEJADO", Despejado::new);
    }

    public Efecto crearEfecto(String nombre) {
        Supplier<Efecto> creador = efectos.get(nombre);

        if (creador == null) {
            throw new IllegalArgumentException("Efecto desconocido: " + nombre);
        }
        return creador.get();
    }

    public EfectoClima crearClima(String nombre) {
        Supplier<EfectoClima> creador = climas.get(nombre);

        if (creador == null) {
            throw new IllegalArgumentException("Clima desconocido: " + nombre);
        }
        return creador.get();
    }
}
