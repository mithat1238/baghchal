package be.kdg.baghchal;


import be.kdg.baghchal.start.StartPresenter;
import be.kdg.baghchal.start.StartView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;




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
    }

    public static void main(String[] args) {
        launch(args);
    }
}