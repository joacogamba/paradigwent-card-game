package controlador;

import javafx.fxml.FXML;
import javafx.beans.binding.Bindings;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;
import java.io.IOException;

import modelo.cartas.Carta;
import modelo.cartas.CartaClima;
import modelo.cartas.CartaCriatura;
import modelo.cartas.TipoAtaque;
import modelo.jugador.Jugador;
import modelo.partida.Partida;
import modelo.partida.TipoObjetivo;
import modelo.tablero.LineaAtaque;

public class TableroControlador {
    @FXML
    private StackPane contenedorTablero;
    @FXML
    private StackPane contenidoTablero;
    @FXML
    private Label labelClima;
    @FXML
    private ImageView imagenClima;
    @FXML
    private Label labelSeleccion;
    @FXML
    private Button botonCancelarSeleccion;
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
    private SeleccionObjetivo seleccionPendiente;

    @FXML
    private void initialize() {
        Scale escala = new Scale();
        escala.xProperty().bind(Bindings.min(1.0, Bindings.min(
                contenedorTablero.widthProperty().divide(781.0),
                contenedorTablero.heightProperty().divide(905.0))));
        escala.yProperty().bind(escala.xProperty());
        contenidoTablero.getTransforms().add(escala);
    }

    public void setPartida(Partida partida) {
        seleccionPendiente = null;
        this.partida = partida;
        actualizarVista();
    }

    @FXML
    private void pasarTurno() {
        if (partida.terminoPartida() || seleccionPendiente != null) {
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
        if (partida.terminoPartida() || seleccionPendiente != null) {
            return;
        }

        if (carta.getTipoObjetivo() != TipoObjetivo.NINGUNO) {
            seleccionPendiente = new SeleccionObjetivo(carta, partida.getJugadorActual());
            actualizarVista();
            if (carta.getTipoObjetivo() == TipoObjetivo.CARTA_DESCARTE) {
                mostrarSelectorDescarte();
            }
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

    @FXML
    private void cancelarSeleccion() {
        seleccionPendiente = null;
        actualizarVista();
    }

    private void seleccionarCriatura(CartaCriatura criatura, Jugador propietario) {
        if (seleccionPendiente == null || partida.terminoPartida()
                || seleccionPendiente.getTipoObjetivo() != TipoObjetivo.CRIATURA) {
            return;
        }

        try {
            seleccionPendiente.seleccionarCriatura(partida, criatura, propietario);
            seleccionPendiente = null;
            actualizarVista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje("No se pudo jugar la carta", e.getMessage());
        }
    }

    private void mostrarSelectorDescarte() {
        SelectorDescarte selector = new SelectorDescarte();
        while (seleccionPendiente != null) {
            var objetivo = selector.mostrar(contenedorTablero.getScene().getWindow(),
                    seleccionPendiente.verCartasDescarte());
            if (objetivo.isEmpty()) {
                cancelarSeleccion();
                return;
            }
            try {
                seleccionPendiente.seleccionarCartaDescarte(partida, objetivo.get());
                seleccionPendiente = null;
                actualizarVista();
            } catch (IllegalArgumentException | IllegalStateException e) {
                mostrarMensaje("No se pudo jugar la carta", e.getMessage());
            }
        }
    }

    private void seleccionarLinea(LineaAtaque linea, Jugador propietario) {
        if (seleccionPendiente == null || partida.terminoPartida()
                || seleccionPendiente.getTipoObjetivo() != TipoObjetivo.LINEA) {
            return;
        }
        try {
            seleccionPendiente.seleccionarLinea(partida, linea, propietario);
            seleccionPendiente = null;
            actualizarVista();
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje("No se pudo jugar la carta", e.getMessage());
        }
    }

    private void mostrarSeleccion() {
        boolean pendiente = seleccionPendiente != null;
        labelSeleccion.setVisible(pendiente);
        botonCancelarSeleccion.setVisible(pendiente);
        manoJugador.setDisable(pendiente);
        botonPasar.setDisable(pendiente || partida.terminoPartida());
        String indicacion = "";
        if (pendiente) {
            switch (seleccionPendiente.getTipoObjetivo()) {
                case LINEA:
                    indicacion = ": seleccioná una de las seis líneas, incluso vacía.";
                    break;
                case CARTA_DESCARTE:
                    indicacion = ": seleccioná una carta de tu descarte.";
                    break;
                default:
                    indicacion = ": seleccioná una criatura del tablero.";
            }
        }
        labelSeleccion.setText(pendiente ? seleccionPendiente.getCarta().getNombre() + indicacion : "");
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
        boolean seleccionarLinea = seleccionPendiente != null
                && seleccionPendiente.getTipoObjetivo() == TipoObjetivo.LINEA;
        contenedor.setPickOnBounds(true);
        contenedor.setCursor(seleccionarLinea ? javafx.scene.Cursor.HAND : javafx.scene.Cursor.DEFAULT);
        contenedor.setStyle(seleccionarLinea
                ? "-fx-border-color: #f3dca9; -fx-border-width: 2; -fx-background-color: rgba(243, 220, 169, 0.18);"
                : "");
        contenedor.setOnMouseClicked(event -> seleccionarLinea(linea, jugador));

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

            if (seleccionPendiente != null && seleccionPendiente.getTipoObjetivo() == TipoObjetivo.CRIATURA) {
                vistaCarta.setCursor(javafx.scene.Cursor.HAND);
                vistaCarta.setStyle("-fx-effect: dropshadow(gaussian, #f3dca9, 6, 0.7, 0, 0);");
            }
            vistaCarta.setOnMouseClicked(event -> {
                if (seleccionPendiente != null && seleccionPendiente.getTipoObjetivo() == TipoObjetivo.CRIATURA) {
                    seleccionarCriatura(criatura, jugador);
                    event.consume();
                }
            });

            contenedor.getChildren().add(vistaCarta);
        }
    }

    private void mostrarClima() {
        CartaClima clima = partida.getTablero().getCartaClimaActual();
        imagenClima.setImage(null);
        imagenClima.setVisible(false);

        if (clima == null) {
            labelClima.setText("Sin clima activo");
            return;
        }

        labelClima.setText("Clima activo: " + clima.getNombre());
        var recurso = getClass().getResource(CatalogoImagenes.obtenerRuta(clima));
        if (recurso != null) {
            imagenClima.setImage(new Image(recurso.toExternalForm()));
            imagenClima.setVisible(true);
        }
    }

    private void actualizarVista() {
        if (partida.terminoPartida()) {
            seleccionPendiente = null;
            manoJugador.setDisable(true);
            botonPasar.setDisable(true);
            try {
                Navegacion.mostrarResultados((Stage) contenedorTablero.getScene().getWindow(), partida);
            } catch (IOException e) {
                mostrarMensaje("No se pudieron mostrar los resultados", e.getMessage());
            }
            return;
        }
        mostrarSeleccion();
        mostrarClima();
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

        Jugador actual = partida.getJugadorActual();

        if (actual == partida.getJugador1()) {
            labelTurno.setText("Turno: Jugador 1");
        } else {
            labelTurno.setText("Turno: Jugador 2");
        }
    }

}
