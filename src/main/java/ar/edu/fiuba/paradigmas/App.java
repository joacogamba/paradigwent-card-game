package ar.edu.fiuba.paradigmas;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import modelo.carga.CargadorMazos;
import modelo.cartas.Carta;
import modelo.jugador.Descarte;
import modelo.jugador.Jugador;
import modelo.jugador.Mano;
import modelo.jugador.Mazo;
import modelo.partida.Partida;

/**
 * JavaFX App
 */
public class App extends Application {


    @Override
    public void start(Stage stage) {
        var javaVersion = SystemInfo.javaVersion();
        var javafxVersion = SystemInfo.javafxVersion();

        var label = new Label("Hello, JavaFX " + javafxVersion + ", running on Java " + javaVersion + ".");
        var scene = new Scene(new StackPane(label), 640, 480);
        stage.setScene(scene);
        stage.show();

        CargadorMazos cargador = new CargadorMazos();

        Mazo mazo1 = cargador.cargarMazo("reinos_del_norte.json");
        Mazo mazo2 = cargador.cargarMazo("reinos_del_norte.json");

        Partida partida = new Partida();

        partida.iniciarPartida(mazo1, mazo2);
    }

    public static void main(String[] args) {
        launch();
    }
}