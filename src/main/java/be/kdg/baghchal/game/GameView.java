package be.kdg.baghchal.game;

import javafx.geometry.*;
import javafx.scene.canvas.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

public class GameView extends BorderPane {
    private final int CEL = 80, GROOTTE = 320;
    private final Canvas    canvas        = new Canvas(GROOTTE, GROOTTE);
    private final Pane      pionPane      = new Pane();
    private final StackPane bordContainer = new StackPane(canvas, pionPane);
    private Label  lblBeurt, lblFase, lblVoorraad, lblOpBord, lblOpgegeten, lblWin;
    private Label  lblNaamGeit, lblNaamTijger;
    private Button btnTerug;

    private static final String STIJL_GEIT   = "-fx-text-fill: #00FBFF; -fx-font-size: 15px; -fx-font-weight: bold;";
    private static final String STIJL_TIJGER = "-fx-text-fill: #FF4500; -fx-font-size: 15px; -fx-font-weight: bold;";
    private static final String STIJL_INACT  = "-fx-text-fill: #888888; -fx-font-size: 15px; -fx-font-weight: normal;";

    public GameView() {
        loadStylesheets();
        initialiseNodes();
        layoutNodes();
    }

    private void loadStylesheets() {
        var style = getClass().getResource("/be/kdg/baghchal/css/style.css");
        var start = getClass().getResource("/be/kdg/baghchal/css/start.css");
        if (style == null) throw new IllegalStateException("CSS niet gevonden: style.css");
        if (start == null) throw new IllegalStateException("CSS niet gevonden: start.css");
        getStylesheets().addAll(style.toExternalForm(), start.toExternalForm());
        getStyleClass().add("game-root");
    }

    private void initialiseNodes() {
        lblBeurt     = maakWaardeLabel();
        lblFase      = maakWaardeLabel();
        lblVoorraad  = maakWaardeLabel();
        lblOpBord    = maakWaardeLabel();
        lblOpgegeten = maakWaardeLabel();
        lblWin       = new Label(); lblWin.getStyleClass().add("win-label");
        lblNaamGeit   = new Label("🐐 -"); lblNaamGeit.setStyle(STIJL_INACT);
        lblNaamTijger = new Label("🐯 -"); lblNaamTijger.setStyle(STIJL_INACT);
        btnTerug = new Button("← Terug"); btnTerug.getStyleClass().add("menu-button-exit");
        pionPane.setMouseTransparent(true);
        bordContainer.setMaxSize(GROOTTE, GROOTTE);
        StackPane.setAlignment(pionPane, Pos.TOP_LEFT);
        tekenBord();
    }

    private void layoutNodes() {
        // Statusbalk met de 5 statboxen gekoppeld aan de correcte labels
        HBox statusBalk = new HBox(15);
        statusBalk.getStyleClass().add("status-balk");
        maakStatBox(statusBalk, "BEURT",    lblBeurt);
        maakStatBox(statusBalk, "FASE",     lblFase);
        maakStatBox(statusBalk, "GEITEN",   lblVoorraad);
        maakStatBox(statusBalk, "OP BORD",  lblOpBord);
        maakStatBox(statusBalk, "DOOD",     lblOpgegeten);

        // Namenrij
        Label lblVs = new Label("vs"); lblVs.setStyle("-fx-text-fill: #888888; -fx-font-size: 14px;");
        HBox namenBalk = new HBox(20, lblNaamGeit, lblVs, lblNaamTijger);
        namenBalk.setAlignment(Pos.CENTER);
        namenBalk.setPadding(new Insets(6, 0, 6, 0));
        namenBalk.getStyleClass().add("status-balk");

        setTop(new VBox(4, statusBalk, namenBalk));
        setCenter(new VBox(20, bordContainer, lblWin, btnTerug) {{
            setAlignment(Pos.CENTER);
        }});
    }

    private Label maakWaardeLabel() {
        Label l = new Label("-");
        l.getStyleClass().add("stat-label-waarde");
        return l;
    }

    private void maakStatBox(HBox parent, String titel, Label waardeLabel) {
        VBox  box  = new VBox(2);
        Label lKop = new Label(titel);
        box.getStyleClass().add("stat-box");
        lKop.getStyleClass().add("stat-label-kop");
        box.getChildren().addAll(lKop, waardeLabel);
        parent.getChildren().add(box);
    }

    private void tekenBord() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setStroke(Color.web("#3A5080")); gc.setLineWidth(2);
        for (int i = 0; i < 5; i++) {
            gc.strokeLine(0, i * CEL, GROOTTE, i * CEL);
            gc.strokeLine(i * CEL, 0, i * CEL, GROOTTE);
        }
        gc.strokeLine(0, 0, GROOTTE, GROOTTE); gc.strokeLine(0, GROOTTE, GROOTTE, 0);
        double mid = GROOTTE / 2.0;
        for (double[] l : new double[][]{{mid,0,0,mid},{0,mid,mid,GROOTTE},{mid,GROOTTE,GROOTTE,mid},{GROOTTE,mid,mid,0}})
            gc.strokeLine(l[0], l[1], l[2], l[3]);
    }

    public void setNamen(String naamGeit, String naamTijger) {
        lblNaamGeit.setText("🐐 " + naamGeit);
        lblNaamTijger.setText("🐯 " + naamTijger);
    }

    public void highlightActieveSpeler(boolean geitAanBeurt) {
        lblNaamGeit.setStyle(geitAanBeurt   ? STIJL_GEIT  : STIJL_INACT);
        lblNaamTijger.setStyle(geitAanBeurt ? STIJL_INACT : STIJL_TIJGER);
    }

    public void updateStatus(String b, String f, int v, int ob, int og) {
        lblBeurt.setText(b); lblFase.setText(f);
        lblVoorraad.setText(String.valueOf(v));
        lblOpBord.setText(String.valueOf(ob));
        lblOpgegeten.setText(String.valueOf(og));
    }

    public void clearPionnen()             { pionPane.getChildren().clear(); }
    public void plaatsTijger(int r, int c) { tekenEmoji("🐯", r, c); }
    public void plaatsGeit(int r, int c)   { tekenEmoji("🐐", r, c); }

    public void highlightVakje(int r, int c, boolean isGeit) {
        Color  kleur = isGeit ? Color.web("#00FBFF") : Color.web("#FF4500");
        Circle hl    = new Circle(c * CEL, r * CEL, 22, kleur.deriveColor(0, 1, 1, 0.2));
        hl.setStroke(kleur); hl.setStrokeWidth(3);
        pionPane.getChildren().add(0, hl);
    }

    private void tekenEmoji(String icon, int r, int c) {
        Label l = new Label(icon); l.setFont(new Font(36));
        l.setLayoutX(c * CEL - 22); l.setLayoutY(r * CEL - 26);
        pionPane.getChildren().add(l);
    }

    public void toonWinmelding(String t, String s) { lblWin.setText(t + " | " + s); }
    public StackPane getBordContainer()            { return bordContainer; }
    public Button    getBtnTerug()                 { return btnTerug; }
}