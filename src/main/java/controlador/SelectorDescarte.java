package controlador;

import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Window;
import modelo.cartas.Carta;

import java.util.List;
import java.util.Optional;

/** Presenta referencias del descarte sin modificarlo ni aplicar reglas de juego. */
public final class SelectorDescarte {
    public Optional<Carta> mostrar(Window propietario, List<Carta> cartas) {
        Dialog<Carta> dialogo = new Dialog<>();
        dialogo.initOwner(propietario);
        dialogo.setTitle("Recuperar carta del descarte");

        Rectangle2D pantalla = Screen.getScreensForRectangle(propietario.getX(), propietario.getY(),
                propietario.getWidth(), propietario.getHeight()).stream()
                .findFirst().orElse(Screen.getPrimary()).getVisualBounds();
        double ancho = Math.min(560, pantalla.getWidth() - 40);
        double alto = Math.min(540, pantalla.getHeight() - 80);

        Label instruccion = new Label("Elegí una carta de tu descarte para devolverla a tu mano.");
        instruccion.setWrapText(true);
        instruccion.setMinHeight(javafx.scene.layout.Region.USE_PREF_SIZE);

        ListView<Carta> lista = new ListView<>();
        lista.getItems().setAll(cartas);
        Label vacio = new Label("Tu descarte está vacío. Podés cancelar sin consumir el turno.");
        vacio.setWrapText(true);
        vacio.setMaxWidth(360);
        lista.setPlaceholder(vacio);
        lista.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        lista.setMinSize(0, 0);
        lista.setFixedCellSize(110);
        VBox contenido = new VBox(12, instruccion, lista);
        contenido.setMinSize(0, 0);
        VBox.setVgrow(lista, Priority.ALWAYS);
        lista.setCellFactory(vista -> new ListCell<Carta>() {
            @Override
            protected void updateItem(Carta carta, boolean vacia) {
                super.updateItem(carta, vacia);
                setText(null);
                setGraphic(null);
                if (vacia || carta == null) {
                    return;
                }

                Label nombre = new Label(carta.getNombre());
                nombre.setWrapText(true);
                nombre.setMinWidth(0);
                nombre.setMaxWidth(Double.MAX_VALUE);
                ImageView imagen = new ImageView();
                imagen.setFitWidth(60);
                imagen.setFitHeight(95);
                imagen.setPreserveRatio(true);
                var recurso = getClass().getResource(CatalogoImagenes.obtenerRuta(carta));
                if (recurso != null) {
                    imagen.setImage(new Image(recurso.toExternalForm()));
                }
                HBox fila = new HBox(12, imagen, nombre);
                fila.setAlignment(Pos.CENTER_LEFT);
                fila.prefWidthProperty().bind(lista.widthProperty().subtract(30));
                HBox.setHgrow(nombre, Priority.ALWAYS);
                setGraphic(fila);
            }
        });

        ButtonType recuperar = new ButtonType("RECUPERAR", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelar = new ButtonType("CANCELAR", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialogo.getDialogPane().getButtonTypes().addAll(recuperar, cancelar);
        dialogo.getDialogPane().setContent(contenido);
        dialogo.getDialogPane().setMinSize(0, 0);
        dialogo.getDialogPane().setPrefSize(ancho, alto - 40);
        dialogo.setOnShown(evento -> {
            // Limitar la ventana completa, incluidas sus decoraciones, al área útil del monitor.
            dialogo.setWidth(ancho);
            dialogo.setHeight(alto);
            dialogo.setX(pantalla.getMinX() + (pantalla.getWidth() - ancho) / 2);
            dialogo.setY(pantalla.getMinY() + (pantalla.getHeight() - alto) / 2);
        });
        dialogo.getDialogPane().lookupButton(recuperar).disableProperty()
                .bind(lista.getSelectionModel().selectedItemProperty().isNull());
        dialogo.setResultConverter(boton -> boton == recuperar
                ? lista.getSelectionModel().getSelectedItem() : null);
        return dialogo.showAndWait();
    }
}
