package be.kdg.baghchal.leaderboard;

import be.kdg.baghchal.database.LeaderboardEntry;
import be.kdg.baghchal.database.LeaderboardRepository;
import javafx.stage.Stage;

import java.util.List;

public class LeaderboardPresenter {

    private static final String[] RANK_COLORS = { "#FFD700", "#C0C0C0", "#CD7F32" };
    private static final String   TEXT_DIM    = "#888888";

    private final LeaderboardView       view;
    private final LeaderboardRepository repository;
    private final Runnable              onBack;

    public LeaderboardPresenter(LeaderboardView view, Stage stage, Runnable onBack) {
        this.view       = view;
        this.onBack     = onBack;
        this.repository = new LeaderboardRepository();

        addEventHandlers();
        loadLeaderboard();
    }

    private void addEventHandlers() {
        view.getBtnBack().setOnAction(e -> onBack.run());
        view.getBtnRefresh().setOnAction(e -> loadLeaderboard());
    }

    private void loadLeaderboard() {
        view.setStatus("Laden…");

        try {
            List<LeaderboardEntry> entries = repository.getLeaderboard();
            updateView(entries);
        } catch (Exception ex) {
            view.setStatus("Fout: " + ex.getMessage());
        }
    }

    private void updateView(List<LeaderboardEntry> entries) {
        view.populateTable(entries);

        for (int i = 0; i < entries.size(); i++) {
            LeaderboardEntry entry = entries.get(i);
            String rankColor = getRankColor(entry.getRank());
            view.addRow(entry, i, rankColor);
        }
    }

    private String getRankColor(int rank) {
        if (rank >= 1 && rank <= 3) {
            return RANK_COLORS[rank - 1];
        }
        return TEXT_DIM;
    }
}