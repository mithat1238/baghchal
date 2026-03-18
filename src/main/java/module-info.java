module kdg.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    requires java.sql;
    requires org.postgresql.jdbc;

    opens be to javafx.fxml;
    exports be.kdg.baghchal;
    opens be.kdg.baghchal to javafx.fxml;
}
