package controlador;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import modelo.carga.CargadorMazos;
import modelo.jugador.Mazo;
import modelo.partida.Partida;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuControlador {
    @FXML
    private void iniciarJuego(ActionEvent evento) throws IOException {
        List<String> facciones = new ArrayList<>(List.of("reinos_del_norte.json", "monstruos.json", "nilfgaard.json"));
        Collections.shuffle(facciones);

        String faccion1 = facciones.get(0);
        String faccion2 = facciones.get(1);

        CargadorMazos cargador = new CargadorMazos();

        Mazo mazo1 = cargador.cargarMazo(faccion1);
        Mazo mazo2 = cargador.cargarMazo(faccion2);

        Partida partida = new Partida();
        partida.iniciarPartida(mazo1, mazo2);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Tablero.fxml"));
        Parent raiz = loader.load();

        TableroControlador controlador = loader.getController();
        controlador.setPartida(partida);

        Stage stage = (Stage) ((Node) evento.getSource()).getScene().getWindow();
        Scene escenaTablero = new Scene(raiz);

        stage.setScene(escenaTablero);
        stage.setResizable(true);
        stage.setMaximized(true);

        System.out.println("Jugador 1: " + faccion1);
        System.out.println("Jugador 2: " + faccion2);
    }

    @FXML
    private void salir() {
        Platform.exit();
    }
}
