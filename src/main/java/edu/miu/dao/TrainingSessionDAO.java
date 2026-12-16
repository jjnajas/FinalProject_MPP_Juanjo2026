package edu.miu.dao;

import edu.miu.database.DatabaseConnection;
import edu.miu.soccertraining.TrainingSession;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrainingSessionDAO {

    public void addSession(TrainingSession session) throws SQLException {

        String sql = "INSERT INTO training_sessions " +
                "(date, exercise_name, duration, intensity, notes) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, session.getDate());
            stmt.setString(2, session.getExerciseName());
            stmt.setInt(3, session.getDuration());
            stmt.setString(4, session.getIntensity());
            stmt.setString(5, session.getNotes());

            stmt.executeUpdate();
        }
    }

    public List<TrainingSession> getAllSessions() throws SQLException {

        List<TrainingSession> sessions = new ArrayList<>();

        String sql = "SELECT * FROM training_sessions";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                TrainingSession session = new TrainingSession(
                        rs.getInt("id"),
                        rs.getString("date"),
                        rs.getString("exercise_name"),
                        rs.getInt("duration"),
                        rs.getString("intensity"),
                        rs.getString("notes")
                );

                sessions.add(session);
            }
        }

        return sessions;
    }


    public void updateSession(TrainingSession session) throws SQLException {

        String sql = "UPDATE training_sessions SET date=?, " +
                "exercise_name=?, duration=?, intensity=?, notes=? " +
                "WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, session.getDate());
            stmt.setString(2, session.getExerciseName());
            stmt.setInt(3, session.getDuration());
            stmt.setString(4, session.getIntensity());
            stmt.setString(5, session.getNotes());
            stmt.setInt(6, session.getId());

            stmt.executeUpdate();
        }
    }

    public void deleteSession(int id) throws SQLException {

        String sql = "DELETE FROM training_sessions WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }
}
