package controlador;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;
import audio.ReproductorMusica;
import java.io.IOException;

public class MenuControlador {
    private ReproductorMusica musicaMenu;
    private final Navegacion navegacion = new Navegacion();

    @FXML
    private void iniciarJuego(ActionEvent evento) throws IOException {
        Stage stage = (Stage) ((Node) evento.getSource()).getScene().getWindow();
        navegacion.iniciarJuego(stage);
        musicaMenu.detener();
        musicaMenu.cerrar();
    }

    @FXML
    private void initialize() {
        musicaMenu = new ReproductorMusica("/audio/menu.wav");
        musicaMenu.reproducir();
    }

    @FXML
    private void salir() {
        musicaMenu.detener();
        musicaMenu.cerrar();
        Platform.exit();
    }
}
