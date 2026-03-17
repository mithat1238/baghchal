package be.kdg.baghchal.Start;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class StartView extends BorderPane {

    private Label  lblTitel;
    private Button btnNieuwSpel;
    private Button btnSpeluitleg;
    private Button btnAfsluiten;
    private VBox   centerBox;

    public StartView() {
        loadStylesheet();
        initialiseNodes();
        layoutNodes();
    }

    private void initialiseNodes() {
        lblTitel = new Label("BAGH CHAL");
        lblTitel.getStyleClass().add("title-label");

        btnNieuwSpel  = new Button("▶   Nieuw Spel");
        btnSpeluitleg = new Button("✦   Speluitleg");
        btnAfsluiten  = new Button("✕   Afsluiten");

        btnNieuwSpel.getStyleClass().add("menu-button");
        btnSpeluitleg.getStyleClass().add("menu-button");
        btnAfsluiten.getStyleClass().add("menu-button-exit");

        centerBox = new VBox(20);
    }

    private void layoutNodes() {
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(60, 80, 60, 80));
        centerBox.getStyleClass().add("start-panel");
        centerBox.getChildren().addAll(
                lblTitel,
                makeDivider(),
                btnNieuwSpel,
                btnSpeluitleg,
                btnAfsluiten
        );

        StackPane wrapper = new StackPane(centerBox);
        wrapper.setPadding(new Insets(40));
        setCenter(wrapper);
    }

    private void loadStylesheet() {
        var resource = getClass().getResource("/be/kdg/baghchal/css/start.css");
        if (resource == null) {
            throw new IllegalStateException("CSS-bestand niet gevonden: /be/kdg/baghchal/css/start.css");
        }
        getStylesheets().add(resource.toExternalForm());
    }

    private Region makeDivider() {
        Region divider = new Region();
        divider.getStyleClass().add("divider");
        return divider;
    }

    public Button getBtnNieuwSpel()  { return btnNieuwSpel; }
    public Button getBtnSpeluitleg() { return btnSpeluitleg; }
    public Button getBtnAfsluiten()  { return btnAfsluiten; }
}