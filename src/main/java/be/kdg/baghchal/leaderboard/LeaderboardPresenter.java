package be.kdg.baghchal.leaderboard;

import be.kdg.baghchal.database.LeaderboardEntry;
import javafx.application.Platform;
import javafx.stage.Stage;
import be.kdg.baghchal.database.LeaderboardRepository;


import java.util.List;

public class LeaderboardPresenter {

    private final LeaderboardView       view;
    private final LeaderboardRepository repository;
    private final Stage                 stage;
    private final Runnable              onBack;   // lambda provided by the caller

    /**
     * @param view       the LeaderboardView to control
     * @param stage      the primary stage (used for scene switches)
     * @param onBack     runnable executed when the Back button is pressed
     */
    public LeaderboardPresenter(LeaderboardView view, Stage stage, Runnable onBack) {
        this.view       = view;
        this.stage      = stage;
        this.onBack     = onBack;
        this.repository = new LeaderboardRepository();

        attachEvents();
        loadLeaderboard();   // load immediately on construction
    }

    // ── Private ───────────────────────────────────────────────────────────────

    private void attachEvents() {
        // Back button – delegate to the caller's runnable
        view.getBtnBack().setOnAction(e -> onBack.run());

        // Refresh button – reload from DB
        view.getBtnRefresh().setOnAction(e -> loadLeaderboard());
    }

    /**
     * Loads the leaderboard on a background thread so the UI stays responsive,
     * then pushes the result back to the JavaFX Application Thread.
     */
    private void loadLeaderboard() {
        view.setStatus("Loading…");

        Thread worker = new Thread(() -> {
            try {
                // Step 2-5 of JDBC happen inside the repository
                List<LeaderboardEntry> entries = repository.getLeaderboard();

                // Push result to UI thread (JavaFX rule: only update UI on FX thread)
                Platform.runLater(() -> view.populateTable(entries));

            } catch (Exception ex) {
                Platform.runLater(() ->
                        view.setStatus("Could not load leaderboard: " + ex.getMessage()));
            }
        });

        worker.setDaemon(true);   // don't block JVM shutdown
        worker.start();
    }
}