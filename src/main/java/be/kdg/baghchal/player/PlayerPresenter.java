package be.kdg.baghchal.player;

import be.kdg.baghchal.game.GameView;
import be.kdg.baghchal.game.GamePresenter;
import be.kdg.baghchal.model.GameModel;
import be.kdg.baghchal.loadscreen.LoadscreenView;
import be.kdg.baghchal.loadscreen.LoadscreenPresenter;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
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
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnStart().setOnAction(e -> startSpel());
        view.getBtnTerug().setOnAction(e -> naarVorige());
    }

    private void updateView() {
        view.verbergFout();
    }

    private void startSpel() {
        try {
            String naam1 = view.getNaamSpeler1();
            String naam2 = tweeSpelers ? view.getNaamSpeler2() : "AI";
            valideerNamen(naam1, naam2);
            view.verbergFout();
            GameModel model    = new GameModel(!tweeSpelers, "SPELER1", "GEIT", naam1, naam2);
            GameView  gameView = new GameView();
            new GamePresenter(gameView, model, stage);
            stage.getScene().setRoot(gameView);
        } catch (IllegalArgumentException e) {
            view.toonFout(e.getMessage());
        } catch (IllegalStateException e) {
            toonFoutmelding(e.getMessage());
        }
    }

    private void valideerNamen(String naam1, String naam2) {
        if (naam1.isEmpty())
            throw new IllegalArgumentException("Vul een naam in voor speler 1.");
        if (tweeSpelers && naam2.isEmpty())
            throw new IllegalArgumentException("Vul een naam in voor speler 2.");
    }

    private void naarVorige() {
        try {
            LoadscreenView loadscreenView = new LoadscreenView();
            new LoadscreenPresenter(loadscreenView, stage);
            stage.setScene(new Scene(loadscreenView, 560, 620));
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