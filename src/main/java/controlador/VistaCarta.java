package controlador;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import modelo.cartas.Carta;
import modelo.cartas.CartaClima;

final class VistaCarta extends VBox {
    static final double ANCHO = 60;
    static final double ALTO = 90;

    VistaCarta(Carta carta) {
        this(carta, null);
    }

    VistaCarta(Carta carta, CartaClima clima) {
        setMinSize(ANCHO, ALTO);
        setPrefSize(ANCHO, ALTO);
        setMaxSize(ANCHO, ALTO);
        setAlignment(Pos.TOP_CENTER);
        setStyle("-fx-background-color: #1b1818; -fx-border-color: #c9a352; -fx-border-width: 1;");
        setAccessibleText(carta.getNombre());

        CatalogoImagenes catalogo = new CatalogoImagenes();
        var recurso = getClass().getResource(catalogo.obtenerRuta(carta));
        Image imagen = recurso == null ? null : new Image(recurso.toExternalForm());
        StackPane ilustracion = new StackPane(crearImagen(imagen, ANCHO - 2, 60));
        ilustracion.setMinSize(ANCHO - 2, 60);
        ilustracion.setPrefSize(ANCHO - 2, 60);
        ilustracion.setMaxSize(ANCHO - 2, 60);

        Label nombre = crearNombre(carta.getNombre(), ANCHO - 2, 10);
        nombre.setMinHeight(28);
        nombre.setPrefHeight(28);
        nombre.setMaxHeight(28);
        getChildren().addAll(ilustracion, nombre);

        Label informacion = new Label();
        informacion.setWrapText(true);
        informacion.setMinWidth(240);
        informacion.setPrefWidth(240);
        informacion.setMaxWidth(240);
        informacion.setMinHeight(javafx.scene.layout.Region.USE_PREF_SIZE);
        informacion.setStyle("-fx-text-fill: #f3dca9; -fx-font-size: 13px;");
        VBox ampliacion = new VBox(8, crearImagen(imagen, 180, 240), crearNombre(carta.getNombre(), 240, 15), informacion);
        ampliacion.setAlignment(Pos.CENTER);
        Tooltip detalle = new Tooltip();
        detalle.setGraphic(ampliacion);
        detalle.setShowDelay(Duration.millis(200));
        detalle.setShowDuration(Duration.INDEFINITE);

        detalle.setOnShowing(evento -> {
            informacion.setText(carta.getDescripcion(clima));
        });

        Tooltip.install(this, detalle);
        parentProperty().addListener((observable, anterior, actual) -> {
            if (actual == null) {
                detalle.hide();
            }
        });
    }

    private ImageView crearImagen(Image imagen, double ancho, double alto) {
        ImageView vista = new ImageView(imagen);
        vista.setFitWidth(ancho);
        vista.setFitHeight(alto);
        vista.setPreserveRatio(true);
        vista.setSmooth(true);
        return vista;
    }

    private Label crearNombre(String texto, double ancho, int tamanio) {
        Label nombre = new Label(texto);
        nombre.setWrapText(true);
        nombre.setAlignment(Pos.CENTER);
        nombre.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        nombre.setMinWidth(ancho);
        nombre.setPrefWidth(ancho);
        nombre.setMaxWidth(ancho);
        nombre.setStyle("-fx-text-fill: #f3dca9; -fx-font-weight: bold; -fx-font-size: " + tamanio + "px;");
        return nombre;
    }
}
