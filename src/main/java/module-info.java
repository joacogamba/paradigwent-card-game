module ar.edu.fiuba.paradigmas {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires javafx.media;

    exports ar.edu.fiuba.paradigmas;

    opens controlador to javafx.fxml;
}
