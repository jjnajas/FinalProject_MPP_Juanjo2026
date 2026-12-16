

## 1. Problem Statement

Amateur and semi-professional soccer players and coaches often struggle to keep track of their training sessions in an organized way. Many rely on paper notebooks or generic notes apps that make it difficult to review past sessions, track intensity, or analyze progress over time.

**Soccer Training Session Manager** is a desktop application that allows users to record, view, edit, and delete training sessions. Each session stores the date, exercise name, duration, intensity level, and optional notes. The application helps players and coaches maintain a clear training history offline.

---

## 2. User Stories

- As a soccer player, I want to add a new training session so that I can keep a permanent record of what I trained.
- As a soccer player, I want to see a list of all my past training sessions so that I can review my training history.
- As a soccer player, I want to edit a previous session so that I can correct mistakes or update notes.
- As a soccer player, I want to delete a session so that I can remove cancelled or incorrect entries.
- As a coach, I want to record intensity and duration so that I can monitor the training load of my players.

---

## 3. Use Cases

**Actors:** Soccer Player / Coach

### Use Case 1: Add Training Session
1. User fills in Date, Exercise Name, Duration, Intensity, and Notes.
2. User clicks **Add Session**.
3. System validates the data and saves it to the database.
4. System refreshes the table and shows a success message.

### Use Case 2: View All Sessions
1. User opens the application.
2. System loads and displays all sessions from the database in a table.

### Use Case 3: Update Training Session
1. User selects a row in the table.
2. System fills the form with the selected data.
3. User modifies the fields and clicks **Update Session**.
4. System saves the changes and refreshes the table.

### Use Case 4: Delete Training Session
1. User selects a row.
2. User clicks **Delete Session** and confirms.
3. System removes the record and refreshes the table.

---

## 4. UML Class Diagram

**Relationships:**
- `TrainingSessionGUI` uses `TrainingSessionDAO` (1)
- `TrainingSessionDAO` uses `DatabaseConnection` (1)
- `TrainingSessionDAO` manages many `TrainingSession` objects (1..*)

---

## 5. UML Object Diagrams

### Object Diagram 1 – Creating a new session

### Object Diagram 2 – Updating an existing session

---

## 6. Database Design and CRUD

### Table: `training_sessions`

| Column         | Type    | Constraints                  |
|----------------|---------|------------------------------|
| id             | INTEGER | PRIMARY KEY AUTOINCREMENT    |
| date           | TEXT    | NOT NULL                     |
| exercise_name  | TEXT    | NOT NULL                     |
| duration       | INTEGER | NOT NULL                     |
| intensity      | TEXT    | NOT NULL                     |
| notes          | TEXT    |                              |

### CRUD Mapping

| Operation | DAO Method              | GUI Action          |
|-----------|-------------------------|---------------------|
| Create    | `addSession()`          | Add Session button  |
| Read      | `getAllSessions()`      | Load table          |
| Update    | `updateSession()`       | Update Session      |
| Delete    | `deleteSession(id)`     | Delete Session      |

---

