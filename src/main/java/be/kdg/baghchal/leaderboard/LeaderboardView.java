package be.kdg.baghchal.leaderboard;

import be.kdg.baghchal.database.LeaderboardEntry;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.List;

public class LeaderboardView extends BorderPane {

    private static final double[] COL_WIDTHS = { 40, 160, 65, 65, 65, 70, 100, 90, 110 };

    private Button     btnBack;
    private Button     btnRefresh;
    private VBox       tableBody;
    private Label      lblStatus;
    private Label      title;
    private HBox       header;
    private HBox       headerRow;
    private ScrollPane scroll;
    private VBox       tableArea;
    private VBox       center;
    private HBox       footer;

    public LeaderboardView() {
        initialiseNodes();
        layoutNodes();
        loadStylesheet();
    }

    private void initialiseNodes() {
        btnBack    = new Button("← Back");
        btnRefresh = new Button("↺ Refresh");
        tableBody  = new VBox(0);
        lblStatus  = new Label();
        title      = new Label("🏆  LEADERBOARD");

        title.getStyleClass().add("header-title");
        lblStatus.getStyleClass().add("status-label");
        btnBack.getStyleClass().add("btn-back");
        btnRefresh.getStyleClass().add("btn-refresh");

        header    = new HBox(title);
        headerRow = buildHeaderRow();
        scroll    = new ScrollPane(tableBody);

        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.getStyleClass().add("scroll-pane");

        tableArea = new VBox(0, headerRow, scroll);
        center    = new VBox(8, tableArea, lblStatus);
        footer    = new HBox(16, btnBack, btnRefresh);
    }

    private void layoutNodes() {
        header.getStyleClass().add("header");
        footer.getStyleClass().add("footer");

        tableArea.setPadding(new Insets(0, 24, 0, 24));
        VBox.setVgrow(scroll, Priority.ALWAYS);

        center.setPadding(new Insets(12, 0, 0, 0));
        VBox.setVgrow(tableArea, Priority.ALWAYS);

        setTop(header);
        setCenter(center);
        setBottom(footer);
    }

    private void loadStylesheet() {
        getStylesheets().add(getClass().getResource("/be/kdg/baghchal/css/leader.css").toExternalForm());
    }

    public void populateTable(List<LeaderboardEntry> entries) {
        tableBody.getChildren().clear();
        lblStatus.setText("");
        if (entries.isEmpty()) lblStatus.setText("No games played yet – be the first on the board!");
    }

    public void addRow(LeaderboardEntry e, int index, String rankColor) {
        tableBody.getChildren().add(buildDataRow(e, index, rankColor));
    }

    public void setStatus(String message) {
        tableBody.getChildren().clear();
        lblStatus.setText(message);
    }

    public Button getBtnBack()    { return btnBack; }
    public Button getBtnRefresh() { return btnRefresh; }

    private HBox buildHeaderRow() {
        HBox row = new HBox(0);
        row.getStyleClass().add("table-header-row");
        row.getChildren().addAll(
                headerCell("#",            COL_WIDTHS[0]),
                headerCell("Player",       COL_WIDTHS[1]),
                headerCell("Played",       COL_WIDTHS[2]),
                headerCell("Wins",         COL_WIDTHS[3]),
                headerCell("Losses",       COL_WIDTHS[4]),
                headerCell("Win %",        COL_WIDTHS[5]),
                headerCell("Total Time",   COL_WIDTHS[6]),
                headerCell("Avg Moves",    COL_WIDTHS[7]),
                headerCell("Avg Sec/Move", COL_WIDTHS[8])
        );
        return row;
    }

    private HBox buildDataRow(LeaderboardEntry e, int index, String rankColor) {
        HBox row = new HBox(0);
        row.getStyleClass().add(index % 2 == 0 ? "row-odd" : "row-even");
        row.getChildren().addAll(
                rankCell(String.valueOf(e.getRank()),                       COL_WIDTHS[0], rankColor),
                dataCell(e.getPlayerName(),                                 COL_WIDTHS[1], "cell-name"),
                dataCell(String.valueOf(e.getGamesPlayed()),                COL_WIDTHS[2], ""),
                dataCell(String.valueOf(e.getWins()),                       COL_WIDTHS[3], "cell-wins"),
                dataCell(String.valueOf(e.getLosses()),                     COL_WIDTHS[4], "cell-losses"),
                dataCell(String.format("%.1f%%", e.getWinPercentage()),     COL_WIDTHS[5], ""),
                dataCell(e.getFormattedPlayTime(),                          COL_WIDTHS[6], ""),
                dataCell(String.format("%.1f",   e.getAvgMovesPerGame()),   COL_WIDTHS[7], ""),
                dataCell(String.format("%.2f",   e.getAvgSecondsPerMove()), COL_WIDTHS[8], "")
        );
        return row;
    }

    private Label headerCell(String text, double width) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.getStyleClass().add("table-header-cell");
        return lbl;
    }

    private Label dataCell(String text, double width, String extraStyle) {
        Label lbl = new Label(text);
        lbl.setPrefWidth(width);
        lbl.getStyleClass().add("cell-default");
        if (!extraStyle.isEmpty()) lbl.getStyleClass().add(extraStyle);
        return lbl;
    }

    private Label rankCell(String text, double width, String color) {
        Label lbl = dataCell(text, width, "cell-rank");
        lbl.setTextFill(Color.web(color));
        return lbl;
    }
}