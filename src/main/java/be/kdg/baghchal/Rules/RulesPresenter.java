package be.kdg.baghchal.Rules;

import be.kdg.baghchal.Start.StartPresenter;
import be.kdg.baghchal.Start.StartView;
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
        view.getBtnTerug().setOnAction(e -> naarStartScherm());
    }

    private void naarStartScherm() {
        StartView      startView = new StartView();
        StartPresenter presenter = new StartPresenter(startView, stage);

        Scene scene = new Scene(startView, 560, 620);
        stage.setScene(scene);
        stage.setFullScreen(true);

    }
}