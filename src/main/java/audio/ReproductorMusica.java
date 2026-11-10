package audio;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;

public class ReproductorMusica {
    private final MediaPlayer reproductor;

    public ReproductorMusica(String ruta) {
        URL recurso = getClass().getResource(ruta);

        if (recurso == null) {
            throw new IllegalArgumentException("No se encontro el audio: " + ruta);
        }

        Media media = new Media(recurso.toExternalForm());
        reproductor = new MediaPlayer(media);
        reproductor.setCycleCount(MediaPlayer.INDEFINITE);
        reproductor.setVolume(0.20);
    }

    public void reproducirUnaVez() {
        reproductor.setCycleCount(1);
        reproductor.play();
    }

    public void reproducirDesdeInicio() {
        reproductor.stop();
        reproductor.setCycleCount(1);
        reproductor.play();
    }

    public void reproducir() {
        reproductor.play();
    }

    public void detener() {
        reproductor.stop();
    }

    public void cerrar() {
        reproductor.dispose();
    }
}
