package controlador;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class MenuControlador {
    @FXML
    private void iniciarJuego() {
        System.out.println("Iniciando Paradigwent");
    }

    @FXML
    private void salir() {
        Platform.exit();
    }
}
