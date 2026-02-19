package krex;

public abstract class Task {
    protected String description;
    protected boolean isDone;
    protected String place; // NEW

    public Task(String description) {
        assert description != null : "description must not be null";
        this.description = description;
        this.isDone = false;
        this.place = null;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getPlace() {
        return place;
    }

    public String getDescription() {
        return description;
    }

    public void markDone() {
        isDone = true;
    }

    public void markUndone() {
        isDone = false;
    }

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
