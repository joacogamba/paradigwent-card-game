package modelo.carga;

import com.google.gson.JsonObject;
import modelo.cartas.*;
import modelo.efectos.Efecto;
import modelo.efectos.clima.EfectoClima;

public class FabricaCartas {
    private final FabricaEfectos fabricaEfectos;

    public FabricaCartas() {
        this.fabricaEfectos = new FabricaEfectos();
    }

    public Carta crearCarta(JsonObject datos, Faccion faccion) {
        String tipo = datos.get("tipo").getAsString();
        String nombre = datos.get("nombre").getAsString();

        switch (tipo) {

            case "CRIATURA":
                return crearCriatura(datos, nombre, faccion);

            case "CRIATURA_ESPECIAL":
                return crearCriaturaEspecial(datos, nombre, faccion);

            case "EFECTO":
                return crearCartaEfecto(datos, nombre, faccion);

            case "CLIMA":
                return crearCartaClima(datos, nombre, faccion);

            default:
                throw new IllegalArgumentException("Tipo de carta desconocido: " + tipo);
        }
    }

    private Carta crearCriatura(JsonObject datos, String nombre, Faccion faccion) {
        int fuerza = datos.get("fuerza").getAsInt();
        TipoAtaque ataque = TipoAtaque.valueOf(datos.get("tipoAtaque").getAsString());

        return new CartaCriatura( nombre, faccion, fuerza, ataque);
    }

    private Carta crearCriaturaEspecial(JsonObject datos, String nombre, Faccion faccion) {
        int fuerza = datos.get("fuerza").getAsInt();
        TipoAtaque ataque = TipoAtaque.valueOf(datos.get("tipoAtaque").getAsString());
        String nombreHabilidad = datos.get("habilidad").getAsString();
        Efecto habilidad = fabricaEfectos.crearEfecto(nombreHabilidad);

        return new CartaCriaturaEspecial(nombre, faccion, fuerza, ataque, habilidad);
    }

    private Carta crearCartaEfecto(JsonObject datos, String nombre, Faccion faccion) {
        String nombreEfecto = datos.get("efecto").getAsString();
        Efecto efecto = fabricaEfectos.crearEfecto(nombreEfecto);

        return new CartaEfecto(nombre, faccion, efecto);
    }

    private Carta crearCartaClima(JsonObject datos, String nombre, Faccion faccion) {
        String nombreClima = datos.get("efecto").getAsString();
        EfectoClima clima = fabricaEfectos.crearClima(nombreClima);

        return new CartaClima(nombre, faccion, clima);
    }
}
