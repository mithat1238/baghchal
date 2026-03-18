package be.kdg.baghchal.loadscreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

public class LoadscreenView extends BorderPane {

    private Label  lblTitel;
    private Button btnTweeSpelers;
    private Button btnVsComputer;
    private Button btnTerug;
    private VBox   centerBox;

    public LoadscreenView() {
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
        lblTitel       = new Label("NIEUW SPEL");
        btnTweeSpelers = new Button("👥   2 Spelers");
        btnVsComputer  = new Button("🤖   Vs Computer");
        btnTerug       = new Button("← Terug");

        lblTitel.getStyleClass().add("title-label");
        btnTweeSpelers.getStyleClass().add("menu-button");
        btnVsComputer.getStyleClass().add("menu-button");
        btnTerug.getStyleClass().add("menu-button-exit");

        centerBox = new VBox(20);
    }

    private void layoutNodes() {
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(60, 80, 60, 80));
        centerBox.getStyleClass().add("start-panel");
        centerBox.getChildren().addAll(
                lblTitel,
                makeDivider(),
                btnTweeSpelers,
                btnVsComputer,
                makeDivider(),
                btnTerug
        );

        StackPane wrapper = new StackPane(centerBox);
        wrapper.setPadding(new Insets(40));
        setCenter(wrapper);
    }

    private Region makeDivider() {
        Region divider = new Region();
        divider.getStyleClass().add("divider");
        return divider;
    }

    public Button getBtnTweeSpelers() { return btnTweeSpelers; }
    public Button getBtnVsComputer()  { return btnVsComputer; }
    public Button getBtnTerug()       { return btnTerug; }
}