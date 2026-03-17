package be.kdg.baghchal.Modus;

import be.kdg.baghchal.Speler.PlayerPresenter;
import be.kdg.baghchal.Speler.PlayerView;
import be.kdg.baghchal.Start.StartPresenter;
import be.kdg.baghchal.Start.StartView;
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
        view.getBtnTweeSpelers().setOnAction(e -> naarSpelerScherm(true));
        view.getBtnVsComputer().setOnAction(e -> naarSpelerScherm(false));
        view.getBtnTerug().setOnAction(e -> naarStartScherm());
    }

    private void naarSpelerScherm(boolean tweeSpelers) {
        PlayerView playerView = new PlayerView(tweeSpelers);
        new PlayerPresenter(playerView, stage, tweeSpelers);
        navigeerNaar(playerView);
    }

    private void naarStartScherm() {
        StartView startView = new StartView();
        new StartPresenter(startView, stage);
        navigeerNaar(startView);
    }

    private void navigeerNaar(Parent root) {
        stage.setScene(new Scene(root, 560, 620));
        stage.setFullScreen(true);
    }
}