package be.kdg.baghchal.Start;

import be.kdg.baghchal.Modus.LoadscreenPresenter;
import be.kdg.baghchal.Modus.LoadscreenView;
import be.kdg.baghchal.Rules.RulesPresenter;
import be.kdg.baghchal.Rules.RulesView;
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
        view.getBtnNieuwSpel().setOnAction(e -> openModusScherm());
        view.getBtnSpeluitleg().setOnAction(e -> openRegelScherm());
        view.getBtnAfsluiten().setOnAction(e -> Platform.exit());
    }

    private void openModusScherm() {
        LoadscreenView loadscreenView = new LoadscreenView();
        new LoadscreenPresenter(loadscreenView, stage);
        navigeerNaar(loadscreenView);
    }

    private void openRegelScherm() {
        RulesView rulesView = new RulesView();
        new RulesPresenter(rulesView, stage);
        navigeerNaar(rulesView);
    }

    private void navigeerNaar(Parent root) {
        stage.setScene(new Scene(root, 560, 620));
        stage.setFullScreen(true);
    }
}