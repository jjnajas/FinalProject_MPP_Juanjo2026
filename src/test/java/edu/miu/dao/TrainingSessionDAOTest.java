package edu.miu.dao;

import edu.miu.database.DatabaseConnection;
import edu.miu.soccertraining.TrainingSession;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class TrainingSessionDAOTest {

    private static TrainingSessionDAO dao;

    @BeforeAll
    static void setUp() {

        System.setProperty("test.db", "true");
        dao = new TrainingSessionDAO();
        DatabaseConnection.initializeDatabase();
        clearTable();
    }

    @AfterAll
    static void tearDown() {
        clearTable();
    }

    private static void clearTable() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("DELETE FROM training_sessions");
        } catch (SQLException e) {
            fail("Could not clear table: " + e.getMessage());
        }
    }

    @Test
    @Order(1)
    @DisplayName("CREATE - should add a new training session")
    void testAddSession() throws SQLException {
        TrainingSession session = new TrainingSession(
                "2026-12-15",
                "Shooting Drill",
                45,
                "High",
                "Focus on left foot"
        );

        dao.addSession(session);

        List<TrainingSession> all = dao.getAllSessions();
        assertEquals(1, all.size());
        assertEquals("Shooting Drill", all.get(0).getExerciseName());
        assertEquals(45, all.get(0).getDuration());
        assertEquals("High", all.get(0).getIntensity());
    }

    @Test
    @Order(2)
    @DisplayName("READ - should retrieve all sessions")
    void testGetAllSessions() throws SQLException {

        dao.addSession(new TrainingSession("2026-12-16", "Passing Practice", 30, "Medium", "Short passes"));
        dao.addSession(new TrainingSession("2026-12-17", "Conditioning", 60, "High", "Interval runs"));

        List<TrainingSession> sessions = dao.getAllSessions();
        assertTrue(sessions.size() >= 3);
    }

    @Test
    @Order(3)
    @DisplayName("UPDATE - should modify an existing session")
    void testUpdateSession() throws SQLException {
        List<TrainingSession> sessions = dao.getAllSessions();
        assertFalse(sessions.isEmpty());

        TrainingSession toUpdate = sessions.get(0);
        toUpdate.setExerciseName("Updated Shooting Drill");
        toUpdate.setDuration(50);
        toUpdate.setIntensity("Medium");
        toUpdate.setNotes("Updated notes");

        dao.updateSession(toUpdate);

        List<TrainingSession> updatedList = dao.getAllSessions();
        TrainingSession updated = updatedList.stream()
                .filter(s -> s.getId() == toUpdate.getId())
                .findFirst()
                .orElseThrow();

        assertEquals("Updated Shooting Drill", updated.getExerciseName());
        assertEquals(50, updated.getDuration());
        assertEquals("Medium", updated.getIntensity());
        assertEquals("Updated notes", updated.getNotes());
    }

    @Test
    @Order(4)
    @DisplayName("DELETE - should remove a session")
    void testDeleteSession() throws SQLException {
        List<TrainingSession> before = dao.getAllSessions();
        assertFalse(before.isEmpty());

        int idToDelete = before.get(0).getId();
        dao.deleteSession(idToDelete);

        List<TrainingSession> after = dao.getAllSessions();
        assertEquals(before.size() - 1, after.size());
        assertTrue(after.stream().noneMatch(s -> s.getId() == idToDelete));
    }
}