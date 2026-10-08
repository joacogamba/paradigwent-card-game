package modelo.carga;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import modelo.cartas.Carta;
import modelo.cartas.Faccion;
import modelo.jugador.Mazo;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

public class CargadorMazos {
    private final Gson gson;

    public CargadorMazos() {
        this.gson = new Gson();
    }

    public JsonObject leerDefinicion(String nombreArchivo) {
        String ruta = "/mazos/" + nombreArchivo;

        InputStream archivo = getClass().getResourceAsStream(ruta);

        if (archivo == null) {
            throw new IllegalArgumentException(
                    "No se encontró el archivo: " + ruta
            );
        }

        try (Reader lector = new InputStreamReader(
                archivo, StandardCharsets.UTF_8)) {

            return gson.fromJson(lector, JsonObject.class);

        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Error al leer el archivo: " + ruta, e
            );
        }
    }

    public Mazo cargarMazo(String nombreArchivo) {
        JsonObject definicion = leerDefinicion(nombreArchivo);

        Faccion faccion = Faccion.valueOf(
                definicion.get("faccion").getAsString()
        );

        JsonArray cartasJson = definicion.getAsJsonArray("cartas");

        Mazo mazo = new Mazo();
        FabricaCartas fabrica = new FabricaCartas();

        for (JsonElement elemento : cartasJson) {
            JsonObject datos = elemento.getAsJsonObject();

            Carta carta = fabrica.crearCarta(datos, faccion);

            mazo.agregarCarta(carta);
        }

        return mazo;
    }
}
