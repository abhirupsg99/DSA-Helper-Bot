package com.user.DSAForgebot.db;

import java.sql.*;
import java.util.*;

public class UserStatsDAO {

    public void incrementSolved(String username, String dataStructure, String difficulty) {
        String updateSql = "UPDATE user_stats SET solved_count = solved_count + 1 " +
                "WHERE username = ? AND data_structure = ? AND difficulty = ?";
        String insertSql = "INSERT INTO user_stats (username, data_structure, difficulty, solved_count) " +
                "VALUES (?, ?, ?, 1)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
            updateStmt.setString(1, username);
            updateStmt.setString(2, dataStructure);
            updateStmt.setString(3, difficulty);
            int affected = updateStmt.executeUpdate();
            if (affected == 0) {
                try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                    insertStmt.setString(1, username);
                    insertStmt.setString(2, dataStructure);
                    insertStmt.setString(3, difficulty);
                    insertStmt.executeUpdate();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Map<String, Map<String, Integer>> getSummary(String username) {
        Map<String, Map<String, Integer>> summary = new LinkedHashMap<>();
        String sql = "SELECT data_structure, difficulty, solved_count FROM user_stats WHERE username = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String ds = rs.getString("data_structure");
                    String diff = rs.getString("difficulty");
                    int count = rs.getInt("solved_count");
                    summary.computeIfAbsent(ds, k -> new LinkedHashMap<>()).put(diff, count);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return summary;
    }


    public TreeMap<String, TreeMap<String, Integer>> getSummaryMap(String username) {
        Map<String, Map<String, Integer>> raw = getSummary(username);
        TreeMap<String, TreeMap<String, Integer>> treeSummary = new TreeMap<>();
        for (Map.Entry<String, Map<String, Integer>> dsEntry : raw.entrySet()) {
            TreeMap<String, Integer> diffMap = new TreeMap<>(dsEntry.getValue());
            treeSummary.put(dsEntry.getKey(), diffMap);
        }
        return treeSummary;
    }


    public void resetStats(String username) {
        String sql = "DELETE FROM user_stats WHERE username = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
