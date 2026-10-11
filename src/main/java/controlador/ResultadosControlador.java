package controlador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import modelo.jugador.Jugador;
import modelo.partida.Partida;

import java.io.IOException;

public class ResultadosControlador {
    @FXML
    private Label labelResultado;

    public void mostrarResultado(Partida partida) {
        if (!partida.terminoPartida()) {
            throw new IllegalStateException("La partida todavía no terminó");
        }
        Jugador ganador = partida.obtenerGanador();
        labelResultado.setText(ganador == null ? "¡Empate!"
                : ganador == partida.getJugador1() ? "¡Ganó el Jugador 1!" : "¡Ganó el Jugador 2!");
    }

    @FXML
    private void jugarDeNuevo(ActionEvent evento) throws IOException {
        Navegacion.iniciarJuego(obtenerStage(evento));
    }

    @FXML
    private void volverAlMenu(ActionEvent evento) throws IOException {
        Navegacion.mostrarMenu(obtenerStage(evento));
    }

    private Stage obtenerStage(ActionEvent evento) {
        return (Stage) ((Node) evento.getSource()).getScene().getWindow();
    }
}
