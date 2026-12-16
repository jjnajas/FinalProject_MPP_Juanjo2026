
package edu.miu.soccertraining;

public class TrainingSession {

    private int id;
    private String date;
    private String exerciseName;
    private int duration;
    private String intensity;
    private String notes;

    public TrainingSession(int id, String date,
                           String exerciseName, int duration,
                           String intensity, String notes) {

        this.id = id;
        this.date = date;
        this.exerciseName = exerciseName;
        this.duration = duration;
        this.intensity = intensity;
        this.notes = notes;
    }

    public TrainingSession(String date, String exerciseName,
                           int duration, String intensity,
                           String notes) {

        this(0, date, exerciseName, duration, intensity, notes);
    }

    public int getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public int getDuration() {
        return duration;
    }

    public String getIntensity() {
        return intensity;
    }

    public String getNotes() {
        return notes;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setExerciseName(String exerciseName) {
        this.exerciseName = exerciseName;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setIntensity(String intensity) {
        this.intensity = intensity;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
