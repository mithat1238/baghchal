module kdg.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens be to javafx.fxml;
    exports be.kdg.baghchal;
    opens be.kdg.baghchal to javafx.fxml;
}