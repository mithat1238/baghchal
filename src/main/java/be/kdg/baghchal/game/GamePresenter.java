package be.kdg.baghchal.game;

import be.kdg.baghchal.database.LeaderboardRepository;
import be.kdg.baghchal.leaderboard.LeaderboardPresenter;
import be.kdg.baghchal.leaderboard.LeaderboardView;
import be.kdg.baghchal.model.GameModel;
import be.kdg.baghchal.player.PlayerPresenter;
import be.kdg.baghchal.player.PlayerView;
import javafx.animation.PauseTransition;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import javafx.util.Duration;

public class GamePresenter {
    private final GameView  view;
    private final GameModel model;
    private final Stage     stage;
    private boolean spelOpgeslagen = false;

    public GamePresenter(GameView view, GameModel model, Stage stage) {
        this.view  = view;
        this.model = model;
        this.stage = stage;
        view.setNamen(model.getNaamGeit(), model.getNaamTijger());
        addEventHandlers();
        updateView();
    }

    private void addEventHandlers() {
        view.getBtnTerug().setOnAction(e -> naarSpelerScherm());
        view.getBordContainer().setOnMouseClicked(e -> verwerkKlik(e.getX(), e.getY()));
    }

    private void verwerkKlik(double x, double y) {
        if (model.isSpelVoorbij()) return;
        int col = (int) Math.round(x / 80.0);
        int row = (int) Math.round(y / 80.0);
        if (row >= 0 && row < 5 && col >= 0 && col < 5) {
            model.verwerkKlik(row, col);
            updateView();
            if (model.isTegenAi() && !model.isGeitAanBeurt()) checkAiZet();
        }
    }

    private void checkAiZet() {
        if (model.isSpelVoorbij()) return;
        PauseTransition pauze = new PauseTransition(Duration.millis(600));
        pauze.setOnFinished(e -> { model.doeAiZet(); updateView(); });
        pauze.play();
    }

    private void updateView() {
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
        String fase  = model.getGeitenInVoorraad() > 0 ? "Plaatsen" : "Bewegen";
        int opBord   = 20 - model.getGeitenInVoorraad() - model.getOpgegetenGeiten();
        view.updateStatus(beurt, fase, model.getGeitenInVoorraad(), opBord, model.getOpgegetenGeiten());
        view.highlightActieveSpeler(model.isGeitAanBeurt());
        if (model.isSpelVoorbij()) {
            view.toonWinmelding(model.getWinnaarTekst(), "Gefeliciteerd!");
            slaSpelOp();
            toonLeaderboardKnop();
        }
    }

    private void slaSpelOp() {
        if (spelOpgeslagen) return;
        spelOpgeslagen = true;
        try {
            LeaderboardRepository repo = new LeaderboardRepository();
            String winnaar = model.getWinnaarVoorDb();
            int zetten = model.getAantalZetten();
            int duur   = model.getSpeelduurSeconden();
            repo.saveGame(model.getNaamGeit(), "goat", winnaar, zetten, duur);
            if (!model.isTegenAi()) {
                repo.saveGame(model.getNaamTijger(), "tiger", winnaar, zetten, duur);
            }
        } catch (Exception e) {
            toonFoutmelding("Score kon niet opgeslagen worden: " + e.getMessage());
        }
    }

    private void toonLeaderboardKnop() {
        view.getBtnTerug().setText("🏆 Leaderboard");
        view.getBtnTerug().setOnAction(e -> naarLeaderboard());
    }

    private void naarLeaderboard() {
        try {
            LeaderboardView lbView = new LeaderboardView();
            new LeaderboardPresenter(lbView, stage, () -> naarSpelerScherm());
            stage.setScene(new Scene(lbView, 900, 620));
            stage.setFullScreen(true);
        } catch (IllegalStateException e) {
            toonFoutmelding(e.getMessage());
        }
    }

    private void naarSpelerScherm() {
        try {
            PlayerView playerView = new PlayerView(!model.isTegenAi());
            new PlayerPresenter(playerView, stage, !model.isTegenAi());
            stage.setScene(new Scene(playerView, 560, 620));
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