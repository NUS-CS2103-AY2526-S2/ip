package krex;

public abstract class Task {
    protected String description;
    protected boolean isDone;
    protected String place;

    public Task(String description) {
        assert description != null : "description must not be null";
        this.description = description;
        this.isDone = false;
        this.place = null;
    }

    // ===== Getters =====

    public String getDescription() {
        return description;
    }

    public boolean isDone() {   // <-- added
        return isDone;
    }

    public String getPlace() {
        return place;
    }

    // ===== Setters =====

    public void setPlace(String place) {
        this.place = place;
    }

    // ===== Marking =====

    public void markDone() {
        isDone = true;
    }

    public void markUndone() {
        isDone = false;
    }

    public void unmarkDone() {   // <-- added (compatibility method)
        markUndone();
    }

    // ===== Display Helpers =====

    public String getStatusIcon() {
        return (isDone ? "X" : " ");
    }

    protected String formatPlace() {
        return place == null ? "" : " (at: " + place + ")";
    }

    @Override
    public String toString() {
        return "[" + getStatusIcon() + "] " + description + formatPlace();
    }
}