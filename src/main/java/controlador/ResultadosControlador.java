package controlador;

import audio.ReproductorMusica;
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
    private ReproductorMusica musicaGanador;
    private final Navegacion navegacion = new Navegacion();

    @FXML
    private void initialize() {
        musicaGanador = new ReproductorMusica("/audio/ganador.wav");
        musicaGanador.reproducirUnaVez();
    }

    public void mostrarResultado(Partida partida) {
        if (!partida.terminoPartida()) {
            throw new IllegalStateException("La partida todavía no terminó");
        }

        Jugador ganador = partida.obtenerGanador();

        if (ganador == null) {
            labelResultado.setText("¡Empate!");

        } else if (ganador == partida.getJugador1()) {
            labelResultado.setText("¡Ganó el Jugador 1!");

        } else {
            labelResultado.setText("¡Ganó el Jugador 2!");
        }
    }

    @FXML
    private void jugarDeNuevo(ActionEvent evento) throws IOException {
        detenerMusica();
        navegacion.iniciarJuego(obtenerStage(evento));
    }

    @FXML
    private void volverAlMenu(ActionEvent evento) throws IOException {
        detenerMusica();
        navegacion.mostrarMenu(obtenerStage(evento));
    }

    private void detenerMusica() {
        if (musicaGanador != null) {
            musicaGanador.detener();
            musicaGanador.cerrar();
            musicaGanador = null;
        }
    }

    private Stage obtenerStage(ActionEvent evento) {
        return (Stage) ((Node) evento.getSource()).getScene().getWindow();
    }
}
