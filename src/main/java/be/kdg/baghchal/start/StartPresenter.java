package be.kdg.baghchal.start;

import be.kdg.baghchal.loadscreen.LoadscreenPresenter;
import be.kdg.baghchal.loadscreen.LoadscreenView;
import be.kdg.baghchal.rules.RulesPresenter;
import be.kdg.baghchal.rules.RulesView;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class StartPresenter {

    private final StartView view;
    private final Stage     stage;

    public StartPresenter(StartView view, Stage stage) {
        this.view  = view;
        this.stage = stage;
        addEventHandlers();
    }

    private void addEventHandlers() {
        view.getBtnNieuwSpel().setOnAction(e -> openModusScherm());
        view.getBtnSpeluitleg().setOnAction(e -> openRegelScherm());
        view.getBtnAfsluiten().setOnAction(e -> Platform.exit());
    }

    private void openModusScherm() {
        try {
            LoadscreenView loadscreenView = new LoadscreenView();
            new LoadscreenPresenter(loadscreenView, stage);
            navigeerNaar(loadscreenView);
        } catch (IllegalStateException e) {
            toonFoutmelding(e.getMessage());
        }
    }

    private void openRegelScherm() {
        try {
            RulesView rulesView = new RulesView();
            new RulesPresenter(rulesView, stage);
            navigeerNaar(rulesView);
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