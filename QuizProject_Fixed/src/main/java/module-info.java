module com.example.quiz {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.quiz to javafx.fxml;
    opens controllers to javafx.fxml;
    opens models to javafx.fxml, javafx.base;
    opens constants to javafx.fxml;

    exports com.example.quiz;
    exports controllers;
    exports models;
    exports constants;
}
