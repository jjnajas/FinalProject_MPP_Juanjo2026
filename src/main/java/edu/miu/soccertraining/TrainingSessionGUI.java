package edu.miu.soccertraining;

import edu.miu.dao.TrainingSessionDAO;
import edu.miu.database.DatabaseConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TrainingSessionGUI extends JFrame {

    private final TrainingSessionDAO dao = new TrainingSessionDAO();

    private JTable table;
    private DefaultTableModel tableModel;

    private JTextField dateField;
    private JTextField exerciseField;
    private JTextField durationField;
    private JComboBox<String> intensityCombo;
    private JTextArea notesArea;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    private Integer selectedId = null;

    public TrainingSessionGUI() {
        setTitle("Soccer Training Session Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        initComponents();
        loadSessions();
    }

    private void initComponents() {

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Training Session Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;


        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        dateField = new JTextField(15);
        formPanel.add(dateField, gbc);


        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Exercise Name:"), gbc);
        gbc.gridx = 1;
        exerciseField = new JTextField(15);
        formPanel.add(exerciseField, gbc);


        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Duration (minutes):"), gbc);
        gbc.gridx = 1;
        durationField = new JTextField(15);
        formPanel.add(durationField, gbc);


        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Intensity:"), gbc);
        gbc.gridx = 1;
        intensityCombo = new JComboBox<>(new String[]{"Low", "Medium", "High"});
        formPanel.add(intensityCombo, gbc);


        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Notes:"), gbc);
        gbc.gridx = 1;
        notesArea = new JTextArea(3, 15);
        notesArea.setLineWrap(true);
        JScrollPane notesScroll = new JScrollPane(notesArea);
        formPanel.add(notesScroll, gbc);


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        addButton = new JButton("Add Session");
        updateButton = new JButton("Update Session");
        deleteButton = new JButton("Delete Session");
        clearButton = new JButton("Clear Form");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);


        String[] columns = {"ID", "Date", "Exercise", "Duration", "Intensity", "Notes"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // make table read-only
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(5).setPreferredWidth(200);

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createTitledBorder("All Training Sessions"));


        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);


        addButton.addActionListener(e -> addSession());
        updateButton.addActionListener(e -> updateSession());
        deleteButton.addActionListener(e -> deleteSession());
        clearButton.addActionListener(e -> clearForm());


        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                selectedId = (Integer) tableModel.getValueAt(row, 0);
                dateField.setText(tableModel.getValueAt(row, 1).toString());
                exerciseField.setText(tableModel.getValueAt(row, 2).toString());
                durationField.setText(tableModel.getValueAt(row, 3).toString());
                intensityCombo.setSelectedItem(tableModel.getValueAt(row, 4).toString());
                notesArea.setText(tableModel.getValueAt(row, 5) != null
                        ? tableModel.getValueAt(row, 5).toString() : "");
            }
        });
    }

    private void loadSessions() {
        try {
            tableModel.setRowCount(0);
            List<TrainingSession> sessions = dao.getAllSessions();
            for (TrainingSession s : sessions) {
                tableModel.addRow(new Object[]{
                        s.getId(),
                        s.getDate(),
                        s.getExerciseName(),
                        s.getDuration(),
                        s.getIntensity(),
                        s.getNotes()
                });
            }
        } catch (SQLException ex) {
            showError("Error loading sessions: " + ex.getMessage());
        }
    }

    private void addSession() {
        try {
            TrainingSession session = getSessionFromForm();
            if (session == null) return;

            dao.addSession(session);
            loadSessions();
            clearForm();
            JOptionPane.showMessageDialog(this, "Session added successfully!");
        } catch (SQLException ex) {
            showError("Error adding session: " + ex.getMessage());
        }
    }

    private void updateSession() {
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Please select a session to update.");
            return;
        }
        try {
            TrainingSession session = getSessionFromForm();
            if (session == null) return;

            session.setId(selectedId);
            dao.updateSession(session);
            loadSessions();
            clearForm();
            JOptionPane.showMessageDialog(this, "Session updated successfully!");
        } catch (SQLException ex) {
            showError("Error updating session: " + ex.getMessage());
        }
    }

    private void deleteSession() {
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "Please select a session to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this session?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.deleteSession(selectedId);
                loadSessions();
                clearForm();
                JOptionPane.showMessageDialog(this, "Session deleted successfully!");
            } catch (SQLException ex) {
                showError("Error deleting session: " + ex.getMessage());
            }
        }
    }

    private TrainingSession getSessionFromForm() {
        String date = dateField.getText().trim();
        String exercise = exerciseField.getText().trim();
        String durationText = durationField.getText().trim();
        String intensity = (String) intensityCombo.getSelectedItem();
        String notes = notesArea.getText().trim();

        if (date.isEmpty() || exercise.isEmpty() || durationText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Date, Exercise Name and Duration are required.");
            return null;
        }

        int duration;
        try {
            duration = Integer.parseInt(durationText);
            if (duration <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Duration must be a positive number.");
            return null;
        }

        return new TrainingSession(date, exercise, duration, intensity, notes);
    }

    private void clearForm() {
        selectedId = null;
        dateField.setText("");
        exerciseField.setText("");
        durationField.setText("");
        intensityCombo.setSelectedIndex(0);
        notesArea.setText("");
        table.clearSelection();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }


    public static void main(String[] args) {

        DatabaseConnection.initializeDatabase();


        SwingUtilities.invokeLater(() -> {
            TrainingSessionGUI gui = new TrainingSessionGUI();
            gui.setVisible(true);
        });
    }
}