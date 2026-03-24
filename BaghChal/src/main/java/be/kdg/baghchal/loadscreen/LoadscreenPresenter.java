package be.kdg.baghchal.loadscreen;

import be.kdg.baghchal.player.PlayerPresenter;
import be.kdg.baghchal.player.PlayerView;
import be.kdg.baghchal.start.StartPresenter;
import be.kdg.baghchal.start.StartView;
import javafx.scene.Parent;
import javafx.scene.Scene;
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
        view.getBtnTweeSpelers().setOnAction(e -> {
            PlayerView playerView = new PlayerView(true);
            new PlayerPresenter(playerView, stage, true);
            navigeerNaar(playerView);
        });

        view.getBtnVsComputer().setOnAction(e -> {
            PlayerView playerView = new PlayerView(false);
            new PlayerPresenter(playerView, stage, false);
            navigeerNaar(playerView);
        });

        view.getBtnTerug().setOnAction(e -> {
            StartView startView = new StartView();
            new StartPresenter(startView, stage);
            navigeerNaar(startView);
        });
    }

    private void navigeerNaar(Parent root) {
        stage.setScene(new Scene(root, 560, 620));
        stage.setFullScreen(true);
    }
}