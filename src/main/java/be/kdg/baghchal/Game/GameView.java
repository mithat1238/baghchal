package be.kdg.baghchal.Game;

import javafx.geometry.*;
import javafx.scene.canvas.*;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

public class GameView extends BorderPane {
    private final int CEL = 80, GROOTTE = 320;
    private Canvas canvas = new Canvas(GROOTTE, GROOTTE);
    private Pane pionPane = new Pane();
    private StackPane bordContainer = new StackPane(canvas, pionPane);
    private Label lblBeurt, lblFase, lblVoorraad, lblOpBord, lblOpgegeten, lblWin;
    private Label lblNaamGeit, lblNaamTijger;
    private javafx.scene.control.Button btnTerug;

    public GameView() {
        try {
            getStylesheets().add(getClass().getResource("/be/kdg/baghchal/css/style.css").toExternalForm());
            getStylesheets().add(getClass().getResource("/be/kdg/baghchal/css/start.css").toExternalForm());
            getStyleClass().add("game-root");
        } catch (Exception e) { setStyle("-fx-background-color: #050A18;"); }

        pionPane.setMouseTransparent(true);
        bordContainer.setMaxSize(GROOTTE, GROOTTE);
        StackPane.setAlignment(pionPane, Pos.TOP_LEFT);

        // Statusbalk
        HBox statusBalk = new HBox(15);
        statusBalk.getStyleClass().add("status-balk");
        lblBeurt     = maakStatBox(statusBalk, "BEURT");
        lblFase      = maakStatBox(statusBalk, "FASE");
        lblVoorraad  = maakStatBox(statusBalk, "GEITEN");
        lblOpBord    = maakStatBox(statusBalk, "OP BORD");
        lblOpgegeten = maakStatBox(statusBalk, "DOOD");

        // Namenrij
        lblNaamGeit   = maakNaamLabel("🐐 -");
        lblNaamTijger = maakNaamLabel("🐯 -");
        Label lblVs = new Label("vs");
        lblVs.setStyle("-fx-text-fill: #888888; -fx-font-size: 14px;");

        HBox namenBalk = new HBox(20, lblNaamGeit, lblVs, lblNaamTijger);
        namenBalk.setAlignment(Pos.CENTER);
        namenBalk.setPadding(new Insets(6, 0, 6, 0));
        namenBalk.getStyleClass().add("status-balk");

        tekenBord();
        lblWin = new Label();
        lblWin.getStyleClass().add("win-label");

        VBox top = new VBox(4, statusBalk, namenBalk);
        setTop(top);
        setCenter(new VBox(20, bordContainer, lblWin, btnTerug) {{ setAlignment(Pos.CENTER); }});
    }

    private Label maakNaamLabel(String tekst) {
        Label l = new Label(tekst);
        l.setStyle("-fx-text-fill: #888888; -fx-font-size: 15px; -fx-font-weight: bold;");
        return l;
    }

    public void setNamen(String naamGeit, String naamTijger) {
        lblNaamGeit.setText("🐐 " + naamGeit);
        lblNaamTijger.setText("🐯 " + naamTijger);
    }

    public void highlightActieveSpeler(boolean geitAanBeurt) {
        lblNaamGeit.setStyle(geitAanBeurt
                ? "-fx-text-fill: #00FBFF; -fx-font-size: 15px; -fx-font-weight: bold;"
                : "-fx-text-fill: #888888; -fx-font-size: 15px; -fx-font-weight: normal;");
        lblNaamTijger.setStyle(!geitAanBeurt
                ? "-fx-text-fill: #FF4500; -fx-font-size: 15px; -fx-font-weight: bold;"
                : "-fx-text-fill: #888888; -fx-font-size: 15px; -fx-font-weight: normal;");
    }

    private Label maakStatBox(HBox parent, String titel) {
        VBox box = new VBox(2);
        box.getStyleClass().add("stat-box");
        Label lKop = new Label(titel); lKop.getStyleClass().add("stat-label-kop");
        Label lWaarde = new Label("-"); lWaarde.getStyleClass().add("stat-label-waarde");
        box.getChildren().addAll(lKop, lWaarde);
        parent.getChildren().add(box);
        return lWaarde;
    }

    private void tekenBord() {
        btnTerug = new javafx.scene.control.Button("← Terug");
        btnTerug.getStyleClass().add("menu-button-exit");
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setStroke(Color.web("#3A5080"));
        gc.setLineWidth(2);
        for (int i = 0; i < 5; i++) {
            gc.strokeLine(0, i * CEL, GROOTTE, i * CEL);
            gc.strokeLine(i * CEL, 0, i * CEL, GROOTTE);
        }
        gc.strokeLine(0, 0, GROOTTE, GROOTTE); gc.strokeLine(0, GROOTTE, GROOTTE, 0);
        double mid = GROOTTE / 2.0;
        gc.strokeLine(mid, 0, 0, mid); gc.strokeLine(0, mid, mid, GROOTTE);
        gc.strokeLine(mid, GROOTTE, GROOTTE, mid); gc.strokeLine(GROOTTE, mid, mid, 0);
    }

    public void updateStatus(String b, String f, int v, int ob, int og) {
        lblBeurt.setText(b); lblFase.setText(f);
        lblVoorraad.setText(String.valueOf(v));
        lblOpBord.setText(String.valueOf(ob));
        lblOpgegeten.setText(String.valueOf(og));
    }

    public void clearPionnen() { pionPane.getChildren().clear(); }
    public void plaatsTijger(int r, int c) { tekenEmoji("🐯", r, c); }
    public void plaatsGeit(int r, int c) { tekenEmoji("🐐", r, c); }

    public void highlightVakje(int r, int c, boolean isGeit) {
        Color kleur = isGeit ? Color.web("#00FBFF") : Color.web("#FF4500");
        Circle hl = new Circle(c * CEL, r * CEL, 22, kleur.deriveColor(0,1,1,0.2));
        hl.setStroke(kleur); hl.setStrokeWidth(3);
        pionPane.getChildren().add(0, hl);
    }

    private void tekenEmoji(String icon, int r, int c) {
        Label l = new Label(icon); l.setFont(new Font(36));
        l.setLayoutX(c * CEL - 22); l.setLayoutY(r * CEL - 26);
        pionPane.getChildren().add(l);
    }

    public void toonWinmelding(String t, String s) { lblWin.setText(t + " | " + s); }
    public StackPane getBordContainer() { return bordContainer; }
    public javafx.scene.control.Button getBtnTerug() { return btnTerug; }
}