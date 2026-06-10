module com.example.jpegstegoproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires tools.jackson.databind;
    requires java.desktop;


    opens com.example.jpegstegoproject to javafx.fxml;
    exports com.example.jpegstegoproject;

}