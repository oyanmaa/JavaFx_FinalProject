module com.example.finalproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires org.java_websocket;
    requires com.google.gson;

    opens com.example.finalproject to javafx.fxml;
    exports com.example.finalproject;
}