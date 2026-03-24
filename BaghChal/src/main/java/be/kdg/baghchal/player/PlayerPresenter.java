package be.kdg.baghchal.player;

import be.kdg.baghchal.game.GameView;
import be.kdg.baghchal.game.GamePresenter;
import be.kdg.baghchal.model.GameModel;
import be.kdg.baghchal.loadscreen.LoadscreenView;
import be.kdg.baghchal.loadscreen.LoadscreenPresenter;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class PlayerPresenter {
    private final PlayerView view;
    private final Stage      stage;
    private final boolean    tweeSpelers;

    public PlayerPresenter(PlayerView view, Stage stage, boolean tweeSpelers) {
        this.view        = view;
        this.stage       = stage;
        this.tweeSpelers = tweeSpelers;
        addEventHandlers();
        view.verbergFout();
    }

    private void addEventHandlers() {
        view.getBtnStart().setOnAction(e -> {
            String naam1 = view.getNaamSpeler1();
            String naam2 = tweeSpelers ? view.getNaamSpeler2() : "AI";

            if (naam1.isEmpty()) {
                view.toonFout("Vul een naam in voor speler 1.");
                return;
            }
            if (tweeSpelers && naam2.isEmpty()) {
                view.toonFout("Vul een naam in voor speler 2.");
                return;
            }

            view.verbergFout();
            GameModel model    = new GameModel(!tweeSpelers, "SPELER1", "GEIT", naam1, naam2);
            GameView  gameView = new GameView();
            new GamePresenter(gameView, model, stage);
            stage.getScene().setRoot(gameView);
        });

        view.getBtnTerug().setOnAction(e -> {
            LoadscreenView loadscreenView = new LoadscreenView();
            new LoadscreenPresenter(loadscreenView, stage);
            stage.setScene(new Scene(loadscreenView, 560, 620));
            stage.setFullScreen(true);
        });
    }
}