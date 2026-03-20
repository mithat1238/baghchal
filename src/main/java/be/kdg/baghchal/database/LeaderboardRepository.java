package be.kdg.baghchal.database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardRepository {

    public List<LeaderboardEntry> getLeaderboard() throws SQLException {
        String sql =
                "SELECT p.player_name, " +
                        "       COUNT(g.game_id)                                          AS games_played, " +
                        "       COUNT(g.game_id) FILTER (WHERE " +
                        "           (g.player_role = 'goat'  AND g.winner = 'goat') OR " +
                        "           (g.player_role = 'tiger' AND g.winner = 'tiger'))     AS wins, " +
                        "       COUNT(g.game_id) FILTER (WHERE " +
                        "           (g.player_role = 'goat'  AND g.winner = 'tiger') OR " +
                        "           (g.player_role = 'tiger' AND g.winner = 'goat'))      AS losses, " +
                        "       SUM(g.duration_seconds)                                   AS total_seconds, " +
                        "       AVG(g.total_moves)                                        AS avg_moves, " +
                        "       AVG(g.duration_seconds * 1.0 / NULLIF(g.total_moves, 0)) AS avg_sec_per_move " +
                        "FROM players p " +
                        "LEFT JOIN games g ON p.player_id = g.player_id " +
                        "GROUP BY p.player_name " +
                        "ORDER BY wins DESC";

        List<LeaderboardEntry> entries = new ArrayList<>();
        int rank = 1;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {

            while (rs.next()) {
                int    gamesPlayed = rs.getInt("games_played");
                int    wins        = rs.getInt("wins");
                double winPct      = gamesPlayed == 0 ? 0.0 : 100.0 * wins / gamesPlayed;
                entries.add(new LeaderboardEntry(
                        rank++,
                        rs.getString("player_name"),
                        gamesPlayed,
                        wins,
                        rs.getInt("losses"),
                        winPct,
                        rs.getInt("total_seconds"),
                        rs.getDouble("avg_moves"),
                        rs.getDouble("avg_sec_per_move")
                ));
            }
        }
        return entries;
    }

    public void saveGame(String playerName, String playerRole,
                         String winner, int totalMoves, int durationSeconds) throws SQLException {

        int playerId = getOrCreatePlayerId(playerName);

        String sql =
                "INSERT INTO games (game_id, player_id, winner, player_role, total_moves, duration_seconds) " +
                        "VALUES ((SELECT COALESCE(MAX(game_id), 0) + 1 FROM games), ?, ?, ?, ?, ?)";

        try (Connection        conn = DatabaseConnection.getConnection();
             PreparedStatement ps   = conn.prepareStatement(sql)) {

            ps.setInt(   1, playerId);
            ps.setString(2, winner);
            ps.setString(3, playerRole);
            ps.setInt(   4, totalMoves);
            ps.setInt(   5, durationSeconds);
            ps.executeUpdate();
        }
    }

    private int getOrCreatePlayerId(String playerName) throws SQLException {
        String selectSql = "SELECT player_id FROM players WHERE player_name = ?";
        String insertSql =
                "INSERT INTO players (player_id, player_name) " +
                        "VALUES ((SELECT COALESCE(MAX(player_id), 0) + 1 FROM players), ?) " +
                        "ON CONFLICT (player_name) DO NOTHING";

        try (Connection conn = DatabaseConnection.getConnection()) {

            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setString(1, playerName);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return rs.getInt("player_id");
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setString(1, playerName);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = conn.prepareStatement(selectSql)) {
                ps.setString(1, playerName);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return rs.getInt("player_id");
                }
            }
        }
        return -1;
    }
}