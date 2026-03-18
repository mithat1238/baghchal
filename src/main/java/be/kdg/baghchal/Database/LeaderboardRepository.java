package be.kdg.baghchal.Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardRepository {

    // ── Read leaderboard ──────────────────────────────────────────────────────

    public List<LeaderboardEntry> getLeaderboard() {
        List<LeaderboardEntry> entries = new ArrayList<>();

        // Calculate all leaderboard columns directly in SQL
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

        Connection connection = DatabaseConnection.getConnection();
        Statement  statement  = null;
        ResultSet  rs         = null;

        try {
            // Step 3 – create statement
            statement = connection.createStatement();

            // Step 4 – execute query
            rs = statement.executeQuery(sql);

            // Step 5 – process ResultSet
            int rank = 1;
            while (rs.next()) {
                int    gamesPlayed = rs.getInt("games_played");
                int    wins        = rs.getInt("wins");
                double winPct      = gamesPlayed == 0 ? 0.0
                        : 100.0 * wins / gamesPlayed;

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
        } catch (SQLException e) {
            System.err.println("Cannot read leaderboard: " + e.getMessage());
        } finally {
            // Step 6 – close statement
            closeQuietly(rs, statement);
        }

        return entries;
    }

    // ── Save a finished game ──────────────────────────────────────────────────

    public void saveGame(String playerName, String playerRole,
                         String winner, int totalMoves, int durationSeconds) {

        int playerId = getOrCreatePlayerId(playerName);
        if (playerId == -1) return;

        int gameId = getNextId("games", "game_id");
        if (gameId == -1) return;

        String sql =
                "INSERT INTO games (game_id, player_id, winner, player_role, total_moves, duration_seconds) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        Connection        connection = DatabaseConnection.getConnection();
        PreparedStatement ps         = null;

        try {
            // Step 3 – prepared statement (prevents SQL injection)
            ps = connection.prepareStatement(sql);
            ps.setInt(   1, gameId);
            ps.setInt(   2, playerId);
            ps.setString(3, winner);
            ps.setString(4, playerRole);
            ps.setInt(   5, totalMoves);
            ps.setInt(   6, durationSeconds);

            // Step 4 – execute update
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Cannot save game: " + e.getMessage());
        } finally {
            // Step 6 – close statement
            closeQuietly(null, ps);
        }
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    /**
     * Looks up the player_id for the given name.
     * If the player does not exist yet, inserts them first.
     */
    private int getOrCreatePlayerId(String playerName) {
        Connection        connection = DatabaseConnection.getConnection();
        PreparedStatement ps         = null;
        ResultSet         rs         = null;

        try {
            // Check if player already exists
            ps = connection.prepareStatement(
                    "SELECT player_id FROM players WHERE player_name = ?");
            ps.setString(1, playerName);
            rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("player_id");
            }

            // Player not found – insert with next available id
            closeQuietly(rs, ps);
            int newId = getNextId("players", "player_id");
            if (newId == -1) return -1;

            ps = connection.prepareStatement(
                    "INSERT INTO players (player_id, player_name) VALUES (?, ?)");
            ps.setInt(   1, newId);
            ps.setString(2, playerName);
            ps.executeUpdate();
            return newId;

        } catch (SQLException e) {
            System.err.println("Cannot get/create player: " + e.getMessage());
            return -1;
        } finally {
            closeQuietly(rs, ps);
        }
    }

    /**
     * Returns MAX(idColumn) + 1 for the given table.
     * Returns 1 when the table is still empty.
     */
    private int getNextId(String table, String idColumn) {
        String sql = "SELECT MAX(" + idColumn + ") FROM " + table;
        Connection connection = DatabaseConnection.getConnection();
        Statement  statement  = null;
        ResultSet  rs         = null;

        try {
            statement = connection.createStatement();
            rs        = statement.executeQuery(sql);
            if (rs.next()) {
                int max = rs.getInt(1);
                return rs.wasNull() ? 1 : max + 1;
            }
        } catch (SQLException e) {
            System.err.println("Cannot get next id: " + e.getMessage());
        } finally {
            closeQuietly(rs, statement);
        }
        return -1;
    }

    private void closeQuietly(ResultSet rs, Statement st) {
        try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
        try { if (st != null) st.close(); } catch (SQLException ignored) {}
    }
}