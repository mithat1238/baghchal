package be.kdg.baghchal.Speler;

import be.kdg.baghchal.Game.GameView;
import be.kdg.baghchal.Game.GamePresenter;
import be.kdg.baghchal.Model.GameModel;
import javafx.stage.Stage;

public class PlayerPresenter {
    private final PlayerView view;
    private final Stage stage;
    private final boolean tweeSpelers;

    public PlayerPresenter(PlayerView view, Stage stage, boolean tweeSpelers) {
        this.view = view;
        this.stage = stage;
        this.tweeSpelers = tweeSpelers;

        view.getBtnStart().setOnAction(e -> startSpel());
        view.getBtnTerug().setOnAction(e -> naarVorige());
    }

    private void startSpel() {
        String naam1 = view.getNaamSpeler1();
        String naam2 = tweeSpelers ? view.getNaamSpeler2() : "AI";

        // Validatie: naam speler 1 mag niet leeg zijn
        if (naam1.isEmpty()) {
            view.toonFout("Vul een naam in voor speler 1.");
            return;
        }
        if (tweeSpelers && naam2.isEmpty()) {
            view.toonFout("Vul een naam in voor speler 2.");
            return;
        }
        view.verbergFout();

        String beginner = view.getWieBegint();
        String rol = view.getSpeler1Rol();

        // Bepaal wie geit en wie tijger is op basis van de gekozen rol
        String naamGeit   = rol.equals("GEIT")   ? naam1 : naam2;
        String naamTijger = rol.equals("TIJGER")  ? naam1 : naam2;

        GameModel model = new GameModel(!tweeSpelers, beginner, rol, naamGeit, naamTijger);
        GameView gameView = new GameView();
        new GamePresenter(gameView, model);

        stage.getScene().setRoot(gameView);
    }

    private void naarVorige() {

    }
}