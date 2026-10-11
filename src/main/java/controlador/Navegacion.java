package controlador;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import modelo.carga.CargadorMazos;
import modelo.partida.Partida;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Carga escenas nuevas sin conservar partidas ni controladores anteriores. */
public final class Navegacion {
    private Navegacion() {}

    static Partida crearPartida() {
        List<String> facciones = new ArrayList<>(List.of(
                "reinos_del_norte.json", "monstruos.json", "nilfgaard.json"));
        Collections.shuffle(facciones);
        CargadorMazos cargador = new CargadorMazos();
        Partida partida = new Partida();
        partida.iniciarPartida(cargador.cargarMazo(facciones.get(0)), cargador.cargarMazo(facciones.get(1)));
        return partida;
    }

    public static void iniciarJuego(Stage stage) throws IOException {
        Partida partida = crearPartida();
        FXMLLoader loader = new FXMLLoader(Navegacion.class.getResource("/fxml/Tablero.fxml"));
        Parent raiz = loader.load();
        TableroControlador controlador = loader.getController();
        controlador.setPartida(partida);
        stage.setScene(new Scene(raiz));
        stage.setResizable(true);
        stage.setMaximized(true);
    }

    public static void mostrarResultados(Stage stage, Partida partida) throws IOException {
        FXMLLoader loader = new FXMLLoader(Navegacion.class.getResource("/fxml/Resultados.fxml"));
        Parent raiz = loader.load();
        ResultadosControlador controlador = loader.getController();
        controlador.mostrarResultado(partida);
        stage.setScene(new Scene(raiz));
    }

    public static void mostrarMenu(Stage stage) throws IOException {
        Parent raiz = FXMLLoader.load(Navegacion.class.getResource("/fxml/Menu.fxml"));
        stage.setScene(new Scene(raiz));
    }
}
