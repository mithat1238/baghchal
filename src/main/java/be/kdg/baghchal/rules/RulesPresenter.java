package be.kdg.baghchal.rules;

import be.kdg.baghchal.start.StartPresenter;
import be.kdg.baghchal.start.StartView;
import javafx.scene.Scene;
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
        view.getBtnTerug().setOnAction(e -> {
            StartView startView = new StartView();
            new StartPresenter(startView, stage);
            stage.setScene(new Scene(startView, 560, 620));
            stage.setFullScreen(true);
        });
    }
}