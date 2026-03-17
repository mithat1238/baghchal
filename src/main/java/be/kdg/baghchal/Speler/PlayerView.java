package be.kdg.baghchal.Speler;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PlayerView extends BorderPane {

    private final boolean tweeSpelers;

    private TextField   txtSpeler1;
    private TextField   txtSpeler2;
    private RadioButton rbSpeler1;
    private RadioButton rbSpeler2;
    private RadioButton rbRandom;
    private RadioButton rbTijger;
    private RadioButton rbGeit;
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

        ToggleGroup toggleBegin = new ToggleGroup();
        rbSpeler1 = maakRadioButton("Speler 1", toggleBegin, false);
        rbSpeler2 = maakRadioButton("Speler 2", toggleBegin, false);
        rbRandom  = maakRadioButton("Random",   toggleBegin, true);

        ToggleGroup toggleStuk = new ToggleGroup();
        rbTijger = maakRadioButton("🐯  Tijger", toggleStuk, true);
        rbGeit   = maakRadioButton("🐐  Geit",   toggleStuk, false);

        btnStart = new Button("▶   Start Spel");
        btnTerug = new Button("← Terug");
        btnStart.getStyleClass().add("menu-button");
        btnTerug.getStyleClass().add("menu-button-exit");

        lblFout = new Label("");
        lblFout.getStyleClass().add("error-label");

        centerBox = new VBox(12);
    }

    private void layoutNodes() {
        VBox beginKeuzeBox = new VBox(8);
        beginKeuzeBox.setAlignment(Pos.CENTER_LEFT);
        beginKeuzeBox.getChildren().addAll(maakLabel("Wie begint?"), rbSpeler1, rbSpeler2, rbRandom);

        VBox stukKeuzeBox = new VBox(8);
        stukKeuzeBox.setAlignment(Pos.CENTER_LEFT);
        stukKeuzeBox.getChildren().addAll(
                maakLabel(tweeSpelers ? "Speler 1 kiest een stuk:" : "Kies je stuk:"),
                rbTijger, rbGeit
        );

        lblSpeler2Visibility(tweeSpelers);

        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(60, 80, 60, 80));
        centerBox.getStyleClass().add("start-panel");
        centerBox.getChildren().addAll(
                maakTitel("SPELERS"),
                makeDivider(),
                maakLabel("Speler 1"), txtSpeler1,
                txtSpeler2,
                beginKeuzeBox,
                stukKeuzeBox,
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

    private RadioButton maakRadioButton(String tekst, ToggleGroup groep, boolean geselecteerd) {
        RadioButton rb = new RadioButton(tekst);
        rb.setToggleGroup(groep);
        rb.setSelected(geselecteerd);
        rb.getStyleClass().add("radio-option");
        return rb;
    }

    private Region makeDivider() {
        Region divider = new Region();
        divider.getStyleClass().add("divider");
        return divider;
    }

    private void lblSpeler2Visibility(boolean zichtbaar) {
        txtSpeler2.setVisible(zichtbaar);
        txtSpeler2.setManaged(zichtbaar);
        rbSpeler2.setVisible(zichtbaar);
        rbSpeler2.setManaged(zichtbaar);
    }

    public void toonFout(String tekst) { lblFout.setText(tekst); }
    public void verbergFout()          { lblFout.setText(""); }

    public Button  getBtnStart()    { return btnStart; }
    public Button  getBtnTerug()    { return btnTerug; }
    public String  getNaamSpeler1() { return txtSpeler1.getText().trim(); }
    public String  getNaamSpeler2() { return txtSpeler2.getText().trim(); }

    public String getWieBegint() {
        if (rbSpeler1.isSelected()) return "SPELER1";
        if (rbSpeler2.isSelected()) return "SPELER2";
        return "RANDOM";
    }

    public String getSpeler1Rol() {
        return rbTijger.isSelected() ? "TIJGER" : "GEIT";
    }
}