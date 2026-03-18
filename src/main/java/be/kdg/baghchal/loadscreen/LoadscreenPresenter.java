package be.kdg.baghchal.loadscreen;

import be.kdg.baghchal.player.PlayerPresenter;
import be.kdg.baghchal.player.PlayerView;
import be.kdg.baghchal.start.StartPresenter;
import be.kdg.baghchal.start.StartView;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class LoadscreenPresenter {

    private final LoadscreenView view;
    private final Stage          stage;

    public LoadscreenPresenter(LoadscreenView view, Stage stage) {
        this.view  = view;
        this.stage = stage;
        addEventHandlers();
    }

    private void addEventHandlers() {
        view.getBtnTweeSpelers().setOnAction(e -> naarSpelerScherm(true));
        view.getBtnVsComputer().setOnAction(e -> naarSpelerScherm(false));
        view.getBtnTerug().setOnAction(e -> naarStartScherm());
    }

    private void naarSpelerScherm(boolean tweeSpelers) {
        try {
            PlayerView playerView = new PlayerView(tweeSpelers);
            new PlayerPresenter(playerView, stage, tweeSpelers);
            navigeerNaar(playerView);
        } catch (IllegalStateException e) {
            toonFoutmelding(e.getMessage());
        }
    }

    private void naarStartScherm() {
        try {
            StartView startView = new StartView();
            new StartPresenter(startView, stage);
            navigeerNaar(startView);
        } catch (IllegalStateException e) {
            toonFoutmelding(e.getMessage());
        }
    }

    private void navigeerNaar(Parent root) {
        stage.setScene(new Scene(root, 560, 620));
        stage.setFullScreen(true);
    }

    private void toonFoutmelding(String boodschap) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Fout");
        alert.setHeaderText("Er is iets fout gegaan");
        alert.setContentText(boodschap);
        alert.showAndWait();
    }
}