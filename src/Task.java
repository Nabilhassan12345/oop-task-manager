public class Task {
    private int id;
    private String title;
    private String category;
    private String priority;
    private boolean completed;

    public Task(int id, String title, String category, String priority) {
        this(id, title, category, priority, false);
    }

    public Task(int id, String title, String category, String priority, boolean completed) {
        setId(id);
        setTitle(title);
        setCategory(category);
        setPriority(priority);
        setCompleted(completed);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Task id must be greater than 0.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        this.title = title.trim();
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Task category cannot be empty.");
        }
        this.category = category.trim();
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        if (priority == null || priority.trim().isEmpty()) {
            throw new IllegalArgumentException("Task priority cannot be empty.");
        }
        String normalized = priority.trim().toUpperCase();
        if (!normalized.equals("HIGH") && !normalized.equals("MEDIUM") && !normalized.equals("LOW")) {
            throw new IllegalArgumentException("Task priority must be HIGH, MEDIUM, or LOW.");
        }
        this.priority = normalized;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Title: %s | Category: %s | Priority: %s | Status: %s",
                id, title, category, priority, completed ? "Completed" : "Pending");
    }
}
