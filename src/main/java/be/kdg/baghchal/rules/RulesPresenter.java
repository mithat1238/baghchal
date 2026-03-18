package be.kdg.baghchal.rules;

import be.kdg.baghchal.start.StartPresenter;
import be.kdg.baghchal.start.StartView;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class RulesPresenter {

    private final RulesView view;
    private final Stage     stage;

    public RulesPresenter(RulesView view, Stage stage) {
        this.view  = view;
        this.stage = stage;
        addEventHandlers();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(e -> naarStartScherm());
    }

    private void naarStartScherm() {
        try {
            StartView startView = new StartView();
            new StartPresenter(startView, stage);
            Scene scene = new Scene(startView, 560, 620);
            stage.setScene(scene);
            stage.setFullScreen(true);
        } catch (IllegalStateException e) {
            toonFoutmelding(e.getMessage());
        }
    }

    private void toonFoutmelding(String boodschap) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Fout");
        alert.setHeaderText("Er is iets fout gegaan");
        alert.setContentText(boodschap);
        alert.showAndWait();
    }
}