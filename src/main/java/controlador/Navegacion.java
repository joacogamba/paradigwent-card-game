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

public final class Navegacion {
    Partida crearPartida() {
        List<String> facciones = new ArrayList<>(List.of("reinos_del_norte.json", "monstruos.json", "nilfgaard.json"));

        Collections.shuffle(facciones);

        CargadorMazos cargador = new CargadorMazos();
        Partida partida = new Partida();

        partida.iniciarPartida(cargador.cargarMazo(facciones.get(0)), cargador.cargarMazo(facciones.get(1)));
        return partida;
    }

    public void iniciarJuego(Stage stage) throws IOException {
        Partida partida = crearPartida();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Tablero.fxml"));

        Parent raiz = loader.load();
        TableroControlador controlador = loader.getController();

        controlador.setPartida(partida);

        stage.setScene(new Scene(raiz));
        stage.setResizable(true);
        stage.setMaximized(true);
    }

    public void mostrarResultados(Stage stage, Partida partida) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Resultados.fxml"));

        Parent raiz = loader.load();
        ResultadosControlador controlador = loader.getController();

        controlador.mostrarResultado(partida);
        stage.setScene(new Scene(raiz));
    }

    public void mostrarMenu(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Menu.fxml"));

        Parent raiz = loader.load();
        stage.setScene(new Scene(raiz));
    }
}
