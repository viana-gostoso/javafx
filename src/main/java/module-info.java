module com.example.javafx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafx to javafx.fxml;
    opens com.example.javafx.controller to javafx.fxml;
    exports com.example.javafx;
}