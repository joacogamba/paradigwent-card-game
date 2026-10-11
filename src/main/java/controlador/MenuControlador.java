package controlador;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuControlador {
    @FXML
    private void iniciarJuego(ActionEvent evento) throws IOException {
        Stage stage = (Stage) ((Node) evento.getSource())
                .getScene().getWindow();
        Navegacion.iniciarJuego(stage);
    }

    @FXML
    private void salir() {
        Platform.exit();
    }
}
