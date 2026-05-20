package com.user.DSAForgebot.db;

import java.sql.*;
import java.util.*;

public class QuestionsDAO {

    // Retrieves question links for the specified difficulty and data structure.
    public List<String> getQuestions(String difficulty, String dataStructure) {
        List<String> questions = new LinkedList<>();
        String sql = "SELECT link FROM questions WHERE difficulty = ? AND data_structure = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, difficulty);
            stmt.setString(2, dataStructure);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    questions.add(rs.getString("link"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error in getQuestions: " + e.getMessage());
            e.printStackTrace();
        }
        return questions;
    }

    // Method to insert a new question into the database(future scope).
    public boolean addQuestion(String difficulty, String dataStructure, String link) {
        String sql = "INSERT INTO questions (difficulty, data_structure, link) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, difficulty);
            stmt.setString(2, dataStructure);
            stmt.setString(3, link);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error in addQuestion: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
