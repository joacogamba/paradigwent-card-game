package controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

import modelo.jugador.Jugador;
import modelo.partida.Partida;

public class TableroControlador {
    @FXML
    private Pane capaTablero;
    @FXML
    private Label labelRonda;
    @FXML
    private Label labelTurno;
    @FXML
    private Label labelVidasJ1;
    @FXML
    private Label labelVidasJ2;
    @FXML
    private Label labelFuerzaJ1;
    @FXML
    private Label labelFuerzaJ2;
    @FXML
    private Button botonPasar;
    private Partida partida;

    public void setPartida(Partida partida) {
        this.partida = partida;
        actualizarVista();
    }

    @FXML
    private void pasarTurno() {
        if (partida.terminoPartida()) {
            return;
        }

        Jugador jugadorActual = partida.getJugadorActual();
        partida.pasar(jugadorActual);
        actualizarVista();
    }

    private void actualizarVista() {
        labelRonda.setText("Ronda: " + partida.getNumeroRonda());

        labelVidasJ1.setText("Jugador 1: " + partida.getJugador1().verVidas() + " vidas");
        labelVidasJ2.setText("Jugador 2: " + partida.getJugador2().verVidas() + " vidas");

        int fuerzaJ1 = partida.getTablero().calcularFuerzaTotal(partida.getJugador1());
        int fuerzaJ2 = partida.getTablero().calcularFuerzaTotal(partida.getJugador2());

        labelFuerzaJ1.setText("Fuerza: " + fuerzaJ1);
        labelFuerzaJ2.setText("Fuerza: " + fuerzaJ2);

        if (partida.terminoPartida()) {
            labelTurno.setText("Partida finalizada");
            botonPasar.setDisable(true);
            return;
        }

        Jugador actual = partida.getJugadorActual();

        if (actual == partida.getJugador1()) {
            labelTurno.setText("Turno: Jugador 1");
        } else {
            labelTurno.setText("Turno: Jugador 2");
        }
    }
}