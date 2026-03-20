package be.kdg.baghchal.start;

import be.kdg.baghchal.loadscreen.LoadscreenPresenter;
import be.kdg.baghchal.loadscreen.LoadscreenView;
import be.kdg.baghchal.rules.RulesPresenter;
import be.kdg.baghchal.rules.RulesView;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
        view.getBtnNieuwSpel().setOnAction(e -> naarLoadscreen());
        view.getBtnSpeluitleg().setOnAction(e -> naarSpeluitleg());
        view.getBtnAfsluiten().setOnAction(e -> Platform.exit());
    }

    private void naarLoadscreen() {
        LoadscreenView loadscreenView = new LoadscreenView();
        new LoadscreenPresenter(loadscreenView, stage);
        navigeerNaar(loadscreenView);
    }

    private void naarSpeluitleg() {
        RulesView rulesView = new RulesView();
        new RulesPresenter(rulesView, stage);
        navigeerNaar(rulesView);
    }

    private void navigeerNaar(Parent root) {
        stage.setScene(new Scene(root, 560, 620));
        stage.setFullScreen(true);
    }
}