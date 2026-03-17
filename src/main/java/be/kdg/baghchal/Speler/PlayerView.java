package be.kdg.baghchal.Speler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PlayerView extends BorderPane {

    private final boolean tweeSpelers;

    private TextField   txtSpeler1;
    private TextField   txtSpeler2;
    private Label       lblSpeler2;
    private Button      btnStart;
    private Button      btnTerug;
    private Label       lblFout;
    private VBox        centerBox;

    public PlayerView(boolean tweeSpelers) {
        this.tweeSpelers = tweeSpelers;
        loadStylesheet();
        initialiseNodes();
        layoutNodes();
    }

    private void loadStylesheet() {
        var resource = getClass().getResource("/be/kdg/baghchal/css/start.css");
        if (resource == null) {
            throw new IllegalStateException("CSS-bestand niet gevonden: /be/kdg/baghchal/css/start.css");
        }
        getStylesheets().add(resource.toExternalForm());
    }

    private void initialiseNodes() {
        txtSpeler1 = maakTextField("Naam speler 1...");
        txtSpeler2 = maakTextField("Naam speler 2...");
        lblSpeler2 = maakLabel("Speler 2 (Leeuw)");

        btnStart = new Button("▶   Start Spel");
        btnTerug = new Button("← Terug");
        btnStart.getStyleClass().add("menu-button");
        btnTerug.getStyleClass().add("menu-button-exit");

        lblFout = new Label("");
        lblFout.getStyleClass().add("error-label");

        centerBox = new VBox(12);
    }

    private void layoutNodes() {
        lblSpeler2Visibility(tweeSpelers);

        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(60, 80, 60, 80));
        centerBox.getStyleClass().add("start-panel");
        centerBox.getChildren().addAll(
                maakTitel("SPELERS"),
                makeDivider(),
                maakLabel("Speler 1 (Geit)"), txtSpeler1,
                lblSpeler2, txtSpeler2,
                lblFout,
                makeDivider(),
                btnStart,
                btnTerug
        );

        StackPane wrapper = new StackPane(centerBox);
        wrapper.setPadding(new Insets(40));
        setCenter(wrapper);
    }

    private Label maakTitel(String tekst) {
        Label lbl = new Label(tekst);
        lbl.getStyleClass().add("title-label");
        return lbl;
    }

    private Label maakLabel(String tekst) {
        Label lbl = new Label(tekst);
        lbl.getStyleClass().add("field-label");
        return lbl;
    }

    private TextField maakTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.getStyleClass().add("name-field");
        return tf;
    }

    private Region makeDivider() {
        Region divider = new Region();
        divider.getStyleClass().add("divider");
        return divider;
    }

    private void lblSpeler2Visibility(boolean zichtbaar) {
        txtSpeler2.setVisible(zichtbaar);
        txtSpeler2.setManaged(zichtbaar);
        lblSpeler2.setVisible(zichtbaar);
        lblSpeler2.setManaged(zichtbaar);
    }

    public void toonFout(String tekst) { lblFout.setText(tekst); }
    public void verbergFout()          { lblFout.setText(""); }

    public Button  getBtnStart()    { return btnStart; }
    public Button  getBtnTerug()    { return btnTerug; }
    public String  getNaamSpeler1() { return txtSpeler1.getText().trim(); }
    public String  getNaamSpeler2() { return txtSpeler2.getText().trim(); }
}