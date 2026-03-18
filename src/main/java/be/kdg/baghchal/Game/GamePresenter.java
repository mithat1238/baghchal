package be.kdg.baghchal.Game;

import be.kdg.baghchal.Model.GameModel;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import be.kdg.baghchal.Speler.PlayerView;
import be.kdg.baghchal.Speler.PlayerPresenter;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GamePresenter {
    private final GameView view;
    private final GameModel model;
    private final Stage stage;

    public GamePresenter(GameView view, GameModel model, Stage stage) {
        this.view = view;
        this.model = model;
        this.stage = stage;

        view.setNamen(model.getNaamGeit(), model.getNaamTijger());

        view.getBtnTerug().setOnAction(e -> {
            PlayerView playerView = new PlayerView(!model.isTegenAi());
            new PlayerPresenter(playerView, stage, !model.isTegenAi());
            stage.setScene(new Scene(playerView, 560, 620));
            stage.setFullScreen(true);
        });

        view.getBordContainer().setOnMouseClicked(e -> {
            if (model.isSpelVoorbij()) return;

            int col = (int) Math.round(e.getX() / 80.0);
            int row = (int) Math.round(e.getY() / 80.0);

            if (row >= 0 && row < 5 && col >= 0 && col < 5) {
                model.verwerkKlik(row, col);
                updateScherm();

                if (model.isTegenAi() && !model.isGeitAanBeurt()) {
                    checkAiZet();
                }
            }
        });

        updateScherm();
    }

    private void checkAiZet() {
        if (model.isTegenAi() && !model.isGeitAanBeurt() && !model.isSpelVoorbij()) {
            PauseTransition pauze = new PauseTransition(Duration.millis(600));
            pauze.setOnFinished(ev -> {
                model.doeAiZet();
                updateScherm();
            });
            pauze.play();
        }
    }

    private void updateScherm() {
        view.clearPionnen();

        if (model.hasSelectie()) {
            boolean isGeit = model.getStukType(model.getSelRij(), model.getSelCol()) == 2;
            view.highlightVakje(model.getSelRij(), model.getSelCol(), isGeit);
        }

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                int type = model.getStukType(r, c);
                if (type == 1) view.plaatsTijger(r, c);
                if (type == 2) view.plaatsGeit(r, c);
            }
        }

        String beurt = model.isGeitAanBeurt() ? "Geit 🐐" : "Tijger 🐯";
        String fase = model.getGeitenInVoorraad() > 0 ? "Plaatsen" : "Bewegen";
        int opBord = 20 - model.getGeitenInVoorraad() - model.getOpgegetenGeiten();

        view.updateStatus(beurt, fase, model.getGeitenInVoorraad(), opBord, model.getOpgegetenGeiten());

        view.highlightActieveSpeler(model.isGeitAanBeurt());

        if (model.isSpelVoorbij()) {
            view.toonWinmelding(model.getWinnaarTekst(), "Gefeliciteerd!");
        }
    }
}