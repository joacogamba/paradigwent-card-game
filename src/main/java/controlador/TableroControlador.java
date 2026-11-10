package controlador;

import audio.ReproductorMusica;
import javafx.fxml.FXML;
import javafx.beans.binding.Bindings;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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
    private VBox pantallaTurno;
    @FXML
    private Label labelProximoTurno;
    @FXML
    private Button botonComenzar;
    @FXML
    private Label labelClima;
    @FXML
    private StackPane imagenClima;
    @FXML
    private Label labelSeleccion;
    @FXML
    private Button botonCancelarSeleccion;
    @FXML
    private HBox manoJugador;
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
    private HBox asedioSuperior;
    @FXML
    private HBox distanciaSuperior;
    @FXML
    private HBox cuerpoSuperior;
    @FXML
    private HBox cuerpoInferior;
    @FXML
    private HBox distanciaInferior;
    @FXML
    private HBox asedioInferior;
    private Partida partida;
    private SeleccionObjetivo seleccionPendiente;
    private Jugador jugadorVisible;
    private int rondaVisible;
    private ReproductorMusica musicaPartida;
    private ReproductorMusica sonidoClima;
    private CartaClima climaConSonido;
    private ReproductorMusica sonidoCarta;
    private final Navegacion navegacion = new Navegacion();

    @FXML
    private void initialize() {
        Scale escala = new Scale();
        escala.xProperty().bind(Bindings.min(1.0, Bindings.min(contenedorTablero.widthProperty().divide(781.0), contenedorTablero.heightProperty().divide(905.0))));

        escala.yProperty().bind(escala.xProperty());
        contenidoTablero.getTransforms().add(escala);

        musicaPartida = new ReproductorMusica("/audio/partida.wav");
        musicaPartida.reproducir();

        sonidoCarta = new ReproductorMusica("/audio/jugar_carta.wav");
    }

    public void detenerMusica() {
        detenerSonidoClima();

        if (musicaPartida != null) {
            musicaPartida.detener();
            musicaPartida.cerrar();
            musicaPartida = null;
        }

        if (sonidoCarta != null) {
            sonidoCarta.cerrar();
            sonidoCarta = null;
        }
    }

    public void setPartida(Partida partida) {
        seleccionPendiente = null;
        jugadorVisible = null;
        rondaVisible = 0;
        this.partida = partida;
        actualizarVista();
    }

    private void mostrarPantallaTurno() {
        contenidoTablero.setVisible(false);
        contenidoTablero.setDisable(true);

        for (HBox cartas : new HBox[] {manoJugador, asedioInferior, distanciaInferior, cuerpoInferior,
                asedioSuperior, distanciaSuperior, cuerpoSuperior}) {
            cartas.getChildren().clear();
        }

        imagenClima.getChildren().clear();
        int numeroJugador = partida.getJugadorActual() == partida.getJugador1() ? 1 : 2;
        labelProximoTurno.setText("Turno del jugador " + numeroJugador);
        pantallaTurno.setManaged(true);
        pantallaTurno.setVisible(true);
        botonComenzar.requestFocus();
    }

    @FXML
    private void comenzarTurno() {
        if (!pantallaTurno.isVisible() || partida.terminoPartida()) {
            return;
        }

        jugadorVisible = partida.getJugadorActual();
        rondaVisible = partida.getNumeroRonda();

        actualizarVista();

        pantallaTurno.setVisible(false);
        pantallaTurno.setManaged(false);
        contenidoTablero.setDisable(false);
        contenidoTablero.setVisible(true);
        contenedorTablero.requestFocus();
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

    @FXML
    private void rendirse() {
        if (partida.terminoPartida() || pantallaTurno.isVisible()) {
            return;
        }

        ButtonType confirmar = new ButtonType("Sí, rendirme", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelar = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "¿Estás seguro de que querés rendirte?", confirmar, cancelar);
        alerta.initOwner(contenedorTablero.getScene().getWindow());
        alerta.setTitle("Rendirse");
        alerta.setHeaderText(null);
        ((Button) alerta.getDialogPane().lookupButton(confirmar)).setDefaultButton(false);
        ((Button) alerta.getDialogPane().lookupButton(cancelar)).setDefaultButton(true);

        if (alerta.showAndWait().orElse(cancelar) == confirmar) {
            partida.rendirse(partida.getJugadorActual());
            seleccionPendiente = null;
            actualizarVista();
        }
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
            sonidoCarta.reproducirDesdeInicio();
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
                || seleccionPendiente.getTipoObjetivo() != TipoObjetivo.CRIATURA
                || !seleccionPendiente.permiteObjetivo(propietario)) {
            return;
        }

        try {
            seleccionPendiente.seleccionarCriatura(partida, criatura, propietario);
            seleccionPendiente = null;
            sonidoCarta.reproducirDesdeInicio();
            actualizarVista();

        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarMensaje("No se pudo jugar la carta", e.getMessage());
        }
    }

    private void mostrarSelectorDescarte() {
        SelectorDescarte selector = new SelectorDescarte();

        while (seleccionPendiente != null) {
            var objetivo = selector.mostrar(contenedorTablero.getScene().getWindow(), seleccionPendiente.verCartasDescarte());

            if (objetivo.isEmpty()) {
                cancelarSeleccion();
                return;
            }

            try {
                seleccionPendiente.seleccionarCartaDescarte(partida, objetivo.get());
                seleccionPendiente = null;
                sonidoCarta.reproducirDesdeInicio();
                actualizarVista();

            } catch (IllegalArgumentException | IllegalStateException e) {
                mostrarMensaje("No se pudo jugar la carta", e.getMessage());
            }
        }
    }

    private void seleccionarLinea(LineaAtaque linea, Jugador propietario) {
        if (seleccionPendiente == null || partida.terminoPartida()
                || seleccionPendiente.getTipoObjetivo() != TipoObjetivo.LINEA
                || !seleccionPendiente.permiteObjetivo(propietario)) {
            return;
        }
        try {
            seleccionPendiente.seleccionarLinea(partida, linea, propietario);
            seleccionPendiente = null;
            sonidoCarta.reproducirDesdeInicio();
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
                    indicacion = ": selecciona una de tus tres lineas, incluso vacia.";
                    break;

                case CARTA_DESCARTE:
                    indicacion = ": selecciona una carta de tu descarte.";
                    break;

                default:
                    indicacion = seleccionPendiente.permiteObjetivo(partida.getJugadorActual())
                            ? ": selecciona una criatura propia."
                            : ": selecciona una criatura rival.";
            }
        }
        labelSeleccion.setText(pendiente ? seleccionPendiente.getCarta().getNombre() + indicacion : "");
    }

    private void mostrarMano(Jugador jugador) {
        manoJugador.getChildren().clear();

        for (Carta carta : jugador.verCartasMano()) {
            VistaCarta vistaCarta = new VistaCarta(carta);
            vistaCarta.setCursor(javafx.scene.Cursor.HAND);

            vistaCarta.setOnMouseClicked(event -> jugarCartaSeleccionada(carta));
            manoJugador.getChildren().add(vistaCarta);
        }
    }
    private void mostrarLinea(Jugador jugador, TipoAtaque tipo, HBox contenedor) {
        contenedor.getChildren().clear();
        contenedor.setSpacing(4);

        LineaAtaque linea = partida.getTablero().obtenerLinea(jugador, tipo);
        boolean seleccionarLinea = seleccionPendiente != null
                && seleccionPendiente.getTipoObjetivo() == TipoObjetivo.LINEA
                && seleccionPendiente.permiteObjetivo(jugador);

        boolean seleccionarCriatura = seleccionPendiente != null
                && seleccionPendiente.getTipoObjetivo() == TipoObjetivo.CRIATURA
                && seleccionPendiente.permiteObjetivo(jugador);

        contenedor.setPickOnBounds(true);
        contenedor.setCursor(seleccionarLinea ? javafx.scene.Cursor.HAND : javafx.scene.Cursor.DEFAULT);
        contenedor.setStyle(seleccionarLinea
                ? "-fx-border-color: #f3dca9; -fx-border-width: 2; -fx-background-color: rgba(243, 220, 169, 0.18);"
                : "");
        contenedor.setOnMouseClicked(seleccionarLinea ? event -> seleccionarLinea(linea, jugador) : null);

        for (CartaCriatura criatura : linea.verCriaturas()) {
            VistaCarta vistaCarta = new VistaCarta(criatura, partida.getTablero().getCartaClimaActual());

            if (seleccionarCriatura) {
                vistaCarta.setCursor(javafx.scene.Cursor.HAND);
                vistaCarta.setStyle(vistaCarta.getStyle() + "-fx-effect: dropshadow(gaussian, #f3dca9, 6, 0.7, 0, 0);");
            }

            vistaCarta.setOnMouseClicked(event -> {
                if (seleccionarCriatura) {
                    seleccionarCriatura(criatura, jugador);
                    event.consume();
                }
            });
            contenedor.getChildren().add(vistaCarta);
        }
    }

    private void mostrarClima() {
        CartaClima clima = partida.getTablero().getCartaClimaActual();

        actualizarSonidoClima(clima);

        imagenClima.getChildren().clear();
        imagenClima.setVisible(false);

        if (clima == null) {
            labelClima.setText("Sin clima activo");
            return;
        }

        labelClima.setText("Clima activo: " + clima.getNombre());
        imagenClima.getChildren().add(new VistaCarta(clima));
        imagenClima.setVisible(true);
    }

    private void actualizarSonidoClima(CartaClima clima) {
        if (clima == climaConSonido) {
            return;
        }

        detenerSonidoClima();
        climaConSonido = clima;

        if (clima == null) {
            return;
        }

        String ruta = obtenerRutaSonidoClima(clima);

        if (ruta != null) {
            sonidoClima = new ReproductorMusica(ruta);
            sonidoClima.reproducir();
        }
    }

    private String obtenerRutaSonidoClima(CartaClima clima) {
        String nombre = clima.getNombre();

        if (nombre.equals("Escarcha") || nombre.equals("Escarcha del Norte") || nombre.equals("Helada Maldita")) {
            return "/audio/escarcha.wav";
        }

        if (nombre.equals("Lluvia de la Campaña")) {
            return "/audio/lluvia.wav";
        }
        return null;
    }

    private void detenerSonidoClima() {
        if (sonidoClima != null) {
            sonidoClima.detener();
            sonidoClima.cerrar();
            sonidoClima = null;
        }

        climaConSonido = null;
    }

    private void actualizarVista() {
        if (partida.terminoPartida()) {
            seleccionPendiente = null;
            manoJugador.setDisable(true);
            botonPasar.setDisable(true);

            try {
                detenerMusica();
                navegacion.mostrarResultados((Stage) contenedorTablero.getScene().getWindow(), partida);

            } catch (IOException e) {
                mostrarMensaje("No se pudieron mostrar los resultados", e.getMessage());
            }
            return;
        }

        if (partida.getJugadorActual() != jugadorVisible || partida.getNumeroRonda() != rondaVisible) {
            mostrarPantallaTurno();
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
        Jugador actual = partida.getJugadorActual();
        Jugador rival = actual == partida.getJugador1() ? partida.getJugador2() : partida.getJugador1();

        mostrarLinea(actual, TipoAtaque.CUERPO_A_CUERPO, cuerpoInferior);
        mostrarLinea(actual, TipoAtaque.DISTANCIA, distanciaInferior);
        mostrarLinea(actual, TipoAtaque.ASEDIO, asedioInferior);

        mostrarLinea(rival, TipoAtaque.CUERPO_A_CUERPO, cuerpoSuperior);
        mostrarLinea(rival, TipoAtaque.DISTANCIA, distanciaSuperior);
        mostrarLinea(rival, TipoAtaque.ASEDIO, asedioSuperior);
        mostrarMano(actual);

        if (actual == partida.getJugador1()) {
            labelTurno.setText("Turno: Jugador 1");
        } else {
            labelTurno.setText("Turno: Jugador 2");
        }
    }

}
