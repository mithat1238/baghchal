package be.kdg.baghchal;

import be.kdg.baghchal.Database.DatabaseConnection;
import be.kdg.baghchal.Start.StartPresenter;
import be.kdg.baghchal.Start.StartView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.sql.Connection;


public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        StartView startView = new StartView();
        StartPresenter presenter = new StartPresenter(startView, primaryStage);
        Scene scene = new Scene(startView, 560, 620);
        primaryStage.setTitle("Bagh Chal");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();

        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("✅ Verbinding gelukt!");
        } else {
            System.out.println("❌ Verbinding mislukt.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}