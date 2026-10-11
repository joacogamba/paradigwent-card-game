package controlador;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

import modelo.cartas.Carta;
import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;
import modelo.jugador.Jugador;
import modelo.partida.Partida;
import modelo.tablero.LineaAtaque;

public class TableroControlador {
    @FXML
    private HBox manoJugador;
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
    @FXML
    private HBox asedioJ2;
    @FXML
    private HBox distanciaJ2;
    @FXML
    private HBox cuerpoJ2;
    @FXML
    private HBox cuerpoJ1;
    @FXML
    private HBox distanciaJ1;
    @FXML
    private HBox asedioJ1;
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

    private void mostrarMensaje(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void jugarCartaSeleccionada(Carta carta) {
        if (partida.terminoPartida()) {
            return;
        }

        if (!(carta instanceof CartaCriatura)) {
            mostrarMensaje(
                    "Carta no implementada",
                    "Por ahora solo se pueden jugar criaturas."
            );
            return;
        }

        Jugador jugadorActual = partida.getJugadorActual();

        try {
            partida.jugarCarta(jugadorActual, carta);
            actualizarVista();

        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje("No se pudo jugar la carta", e.getMessage());
        }
    }

    private void mostrarMano(Jugador jugador) {
        manoJugador.getChildren().clear();

        for (Carta carta : jugador.verCartasMano()) {
            String ruta = CatalogoImagenes.obtenerRuta(carta);
            var recurso = getClass().getResource(ruta);

            if (recurso == null) {
                System.err.println("No se encontró la imagen: " + ruta);
                continue;
            }

            Image imagen = new Image(recurso.toExternalForm());
            ImageView vistaCarta = new ImageView(imagen);

            vistaCarta.setFitWidth(60);
            vistaCarta.setFitHeight(105);
            vistaCarta.setPreserveRatio(true);
            vistaCarta.setSmooth(true);
            vistaCarta.setCursor(javafx.scene.Cursor.HAND);

            vistaCarta.setOnMouseClicked(event -> jugarCartaSeleccionada(carta));

            manoJugador.getChildren().add(vistaCarta);
        }
    }
    private void mostrarLinea(Jugador jugador, TipoAtaque tipo, HBox contenedor) {
        contenedor.getChildren().clear();

        LineaAtaque linea = partida.getTablero().obtenerLinea(jugador, tipo);

        for (CartaCriatura criatura : linea.verCriaturas()) {
            String ruta = CatalogoImagenes.obtenerRuta(criatura);
            var recurso = getClass().getResource(ruta);

            if (recurso == null) {
                System.err.println("No se encontró la imagen: " + ruta);
                continue;
            }

            Image imagen = new Image(recurso.toExternalForm());
            ImageView vistaCarta = new ImageView(imagen);

            vistaCarta.setFitWidth(45);
            vistaCarta.setFitHeight(65);
            vistaCarta.setPreserveRatio(true);
            vistaCarta.setSmooth(true);

            contenedor.getChildren().add(vistaCarta);
        }
    }

    private void actualizarVista() {
        labelRonda.setText("Ronda: " + partida.getNumeroRonda());

        labelVidasJ1.setText("Jugador 1: " + partida.getJugador1().verVidas() + " vidas");

        labelVidasJ2.setText("Jugador 2: " + partida.getJugador2().verVidas() + " vidas");

        int fuerzaJ1 = partida.getTablero().calcularFuerzaTotal(partida.getJugador1());

        int fuerzaJ2 = partida.getTablero().calcularFuerzaTotal(partida.getJugador2());

        labelFuerzaJ1.setText("Fuerza: " + fuerzaJ1);
        labelFuerzaJ2.setText("Fuerza: " + fuerzaJ2);
        // Líneas del jugador 1.
        mostrarLinea(partida.getJugador1(), TipoAtaque.CUERPO_A_CUERPO, cuerpoJ1);

        mostrarLinea(partida.getJugador1(), TipoAtaque.DISTANCIA, distanciaJ1);

        mostrarLinea(partida.getJugador1(), TipoAtaque.ASEDIO, asedioJ1);

        // Líneas del jugador 2.
        mostrarLinea(partida.getJugador2(), TipoAtaque.CUERPO_A_CUERPO, cuerpoJ2);

        mostrarLinea(partida.getJugador2(), TipoAtaque.DISTANCIA, distanciaJ2);

        mostrarLinea(partida.getJugador2(), TipoAtaque.ASEDIO, asedioJ2);
        mostrarMano(partida.getJugadorActual());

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