package be.kdg.baghchal.Leaderboard;

import be.kdg.baghchal.Database.LeaderboardEntry;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

/**
 * Leaderboard screen – styled to match the existing dark game theme.
 *
 * Layout:
 *   ┌──────────────────────────────────────┐
 *   │  🏆  LEADERBOARD  (header)           │
 *   ├──────────────────────────────────────┤
 *   │  column headers                      │
 *   │  row 1 … row N  (scrollable)         │
 *   ├──────────────────────────────────────┤
 *   │  [← Back]   [↺ Refresh]             │
 *   └──────────────────────────────────────┘
 */
public class LeaderboardView extends BorderPane {

    // ── Column headers ────────────────────────────────────────────────────────
    private static final String[] HEADERS = {
            "#", "Player", "Played", "Wins", "Losses", "Win %",
            "Total Time", "Avg Moves", "Avg Sec/Move"
    };

    // ── Column widths (px) ────────────────────────────────────────────────────
    private static final double[] COL_WIDTHS = {
            40, 160, 65, 65, 65, 70, 100, 90, 110
    };

    // ── Colours that match GameView ───────────────────────────────────────────
    private static final String BG        = "#050A18";
    private static final String ACCENT1   = "#00FBFF";
    private static final String ACCENT2   = "#FF4500";
    private static final String GRID_LINE = "#1A2840";
    private static final String ROW_ODD   = "#0C1428";
    private static final String ROW_EVEN  = "#080E1E";
    private static final String TEXT_DIM  = "#888888";

    // ── Controls exposed to the presenter ────────────────────────────────────
    private final Button btnBack    = new Button("← Back");
    private final Button btnRefresh = new Button("↺ Refresh");
    private final VBox   tableBody  = new VBox(0);
    private final Label  lblStatus  = new Label();

    public LeaderboardView() {
        setStyle("-fx-background-color: " + BG + ";");

        // ── Top header ──────────────────────────────────────────────────────
        Label title = new Label("🏆  LEADERBOARD");
        title.setFont(Font.font("Monospace", FontWeight.BOLD, 28));
        title.setTextFill(Color.web(ACCENT1));

        HBox header = new HBox(title);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(24, 0, 16, 0));
        header.setStyle(
                "-fx-background-color: " + BG + "; " +
                        "-fx-border-color: " + GRID_LINE + "; " +
                        "-fx-border-width: 0 0 1 0;");

        // ── Column header row ───────────────────────────────────────────────
        HBox headerRow = buildHeaderRow();

        // ── Scrollable table body ───────────────────────────────────────────
        tableBody.setStyle("-fx-background-color: transparent;");

        ScrollPane scroll = new ScrollPane(tableBody);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle(
                "-fx-background: " + BG + "; " +
                        "-fx-background-color: transparent; " +
                        "-fx-border-color: transparent;");

        VBox tableArea = new VBox(0, headerRow, scroll);
        tableArea.setPadding(new Insets(0, 24, 0, 24));
        VBox.setVgrow(scroll, Priority.ALWAYS);

        // ── Status label ────────────────────────────────────────────────────
        lblStatus.setFont(Font.font("Monospace", 14));
        lblStatus.setTextFill(Color.web(TEXT_DIM));
        lblStatus.setAlignment(Pos.CENTER);

        VBox center = new VBox(8, tableArea, lblStatus);
        VBox.setVgrow(tableArea, Priority.ALWAYS);
        center.setPadding(new Insets(12, 0, 0, 0));

        // ── Bottom buttons ──────────────────────────────────────────────────
        styleButton(btnBack,    ACCENT2);
        styleButton(btnRefresh, ACCENT1);

        HBox footer = new HBox(16, btnBack, btnRefresh);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(16, 0, 24, 0));
        footer.setStyle(
                "-fx-background-color: " + BG + "; " +
                        "-fx-border-color: " + GRID_LINE + "; " +
                        "-fx-border-width: 1 0 0 0;");

        setTop(header);
        setCenter(center);
        setBottom(footer);
    }

    // ── Public API for the presenter ──────────────────────────────────────────

    /** Replaces all table rows with the supplied leaderboard data. */
    public void populateTable(List<LeaderboardEntry> entries) {
        tableBody.getChildren().clear();
        lblStatus.setText("");

        if (entries.isEmpty()) {
            lblStatus.setText("No games played yet – be the first on the board!");
            return;
        }

        for (int i = 0; i < entries.size(); i++) {
            tableBody.getChildren().add(buildDataRow(entries.get(i), i));
        }
    }

    /** Shows a status/loading/error message inside the table area. */
    public void setStatus(String message) {
        tableBody.getChildren().clear();
        lblStatus.setText(message);
    }

    public Button getBtnBack()    { return btnBack; }
    public Button getBtnRefresh() { return btnRefresh; }

    // ── Private builders ──────────────────────────────────────────────────────

    private HBox buildHeaderRow() {
        HBox row = new HBox(0);
        row.setStyle("-fx-background-color: " + GRID_LINE + "; -fx-padding: 8 0 8 0;");

        for (int i = 0; i < HEADERS.length; i++) {
            Label lbl = new Label(HEADERS[i]);
            lbl.setPrefWidth(COL_WIDTHS[i]);
            lbl.setFont(Font.font("Monospace", FontWeight.BOLD, 12));
            lbl.setTextFill(Color.web(ACCENT1));
            lbl.setPadding(new Insets(0, 6, 0, 6));
            row.getChildren().add(lbl);
        }
        return row;
    }

    private HBox buildDataRow(LeaderboardEntry e, int index) {
        HBox row = new HBox(0);
        String bg = (index % 2 == 0) ? ROW_ODD : ROW_EVEN;
        row.setStyle("-fx-background-color: " + bg + "; -fx-padding: 7 0 7 0;");

        row.setOnMouseEntered(ev ->
                row.setStyle("-fx-background-color: #0F1E38; -fx-padding: 7 0 7 0;"));
        row.setOnMouseExited(ev ->
                row.setStyle("-fx-background-color: " + bg + "; -fx-padding: 7 0 7 0;"));

        String rankColor = switch (e.getRank()) {
            case 1  -> "#FFD700";
            case 2  -> "#C0C0C0";
            case 3  -> "#CD7F32";
            default -> TEXT_DIM;
        };

        String[] cells = {
                String.valueOf(e.getRank()),
                e.getPlayerName(),
                String.valueOf(e.getGamesPlayed()),
                String.valueOf(e.getWins()),
                String.valueOf(e.getLosses()),
                String.format("%.1f%%", e.getWinPercentage()),
                e.getFormattedPlayTime(),
                String.format("%.1f",  e.getAvgMovesPerGame()),
                String.format("%.2f",  e.getAvgSecondsPerMove())
        };

        for (int i = 0; i < cells.length; i++) {
            Label lbl = new Label(cells[i]);
            lbl.setPrefWidth(COL_WIDTHS[i]);
            lbl.setPadding(new Insets(0, 6, 0, 6));
            lbl.setFont(Font.font("Monospace", 13));

            if (i == 0) {
                lbl.setTextFill(Color.web(rankColor));
                lbl.setFont(Font.font("Monospace", FontWeight.BOLD, 13));
            } else if (i == 1) {
                lbl.setTextFill(Color.web(ACCENT1));
            } else if (i == 3) {
                lbl.setTextFill(Color.web("#00FF88"));   // wins – green
            } else if (i == 4) {
                lbl.setTextFill(Color.web(ACCENT2));     // losses – orange
            } else {
                lbl.setTextFill(Color.WHITE);
            }
            row.getChildren().add(lbl);
        }
        return row;
    }

    private void styleButton(Button btn, String color) {
        String base =
                "-fx-background-color: transparent; " +
                        "-fx-border-color: " + color + "; " +
                        "-fx-border-radius: 4; " +
                        "-fx-text-fill: " + color + "; " +
                        "-fx-font-family: Monospace; " +
                        "-fx-font-size: 14px; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 8 24 8 24;";
        String hover =
                "-fx-background-color: " + color + "22; " +
                        "-fx-border-color: " + color + "; " +
                        "-fx-border-radius: 4; " +
                        "-fx-text-fill: " + color + "; " +
                        "-fx-font-family: Monospace; " +
                        "-fx-font-size: 14px; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 8 24 8 24;";

        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited( e -> btn.setStyle(base));
    }
}