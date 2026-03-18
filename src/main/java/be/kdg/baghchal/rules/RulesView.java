package be.kdg.baghchal.rules;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class RulesView extends BorderPane {

    private Button btnTerug;
    private VBox   contentBox;
    private HBox   topBar;

    public RulesView() {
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
        btnTerug   = new Button("← Terug");
        contentBox = new VBox(16);
        topBar     = new HBox();

        btnTerug.getStyleClass().add("menu-button-exit");
    }

    private void layoutNodes() {

        Label lblTitel = new Label("SPELUITLEG");
        lblTitel.getStyleClass().add("rules-section-title");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(16, 24, 16, 24));
        topBar.getStyleClass().add("top-bar");
        topBar.getChildren().addAll(btnTerug, spacer, lblTitel);

        contentBox.setPadding(new Insets(32, 40, 32, 40));
        contentBox.getChildren().addAll(
                maakTitel("🎯  Doel van het Spel"),
                maakTekst("🐯  Tijgers: vang 5 geiten om te winnen."),
                maakTekst("🐐  Geiten: blokkeer alle tijgers zodat ze niet meer kunnen bewegen."),
                makeDivider(),
                maakTitel("🔄  Spelverloop"),
                maakTekst("Fase 1 — De 20 geiten worden één voor één geplaatst. Geiten mogen nog niet bewegen."),
                maakTekst("Fase 2 — Zodra alle 20 geiten geplaatst zijn, mogen geiten ook bewegen."),
                maakTekst("Tijgers mogen vanaf het begin bewegen en slaan."),
                makeDivider(),
                maakTitel("📐  Bewegingsregels"),
                maakTekst("Alle stukken bewegen langs de lijnen naar een aangrenzend leeg punt."),
                maakTekst("🐯  Tijgers kunnen over een geit springen naar een leeg punt direct achter de geit — de geit wordt gevangen."),
                maakTekst("🐐  Geiten mogen niet springen over andere stukken."),
                makeDivider(),
                maakTitel("🏆  Wincondities"),
                maakTekst("🐯  Tijgers winnen als ze 5 geiten gevangen hebben."),
                maakTekst("🐐  Geiten winnen als alle 4 tijgers geblokkeerd zijn en niet meer kunnen bewegen.")
        );

        setStyle("-fx-background-color: #050A18;");
        setTop(topBar);
        setCenter(contentBox);
    }

    private Label maakTitel(String tekst) {
        Label lbl = new Label(tekst);
        lbl.getStyleClass().add("rules-section-title");
        return lbl;
    }

    private Label maakTekst(String tekst) {
        Label lbl = new Label(tekst);
        lbl.getStyleClass().add("rules-text");
        lbl.setWrapText(true);
        return lbl;
    }

    private Region makeDivider() {
        Region divider = new Region();
        divider.getStyleClass().add("divider");
        return divider;
    }

    public Button getBtnTerug() { return btnTerug; }
}