module com.pruebas {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.pruebas to javafx.fxml;
    exports com.pruebas;
}
