import java.util.ArrayList;
import java.util.Comparator;

public class TaskManager {
    private final ArrayList<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public ArrayList<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public int getNextId() {
        return nextId;
    }

    public Task addTask(String title, String category, String priority) {
        Task task = new Task(nextId++, title, category, priority);
        tasks.add(task);
        return task;
    }

    public boolean deleteTaskById(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        return tasks.remove(task);
    }

    public boolean markTaskCompleted(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        if (task.isCompleted()) {
            return false;
        }
        task.setCompleted(true);
        return true;
    }

    public boolean updateTaskById(int id, String newTitle, String newCategory, String newPriority) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        task.setTitle(newTitle);
        task.setCategory(newCategory);
        task.setPriority(newPriority);
        return true;
    }

    public ArrayList<Task> searchByTitle(String keyword) {
        ArrayList<Task> results = new ArrayList<>();
        String searchText = keyword == null ? "" : keyword.trim().toLowerCase();
        if (searchText.isEmpty()) {
            return results;
        }

        for (Task task : tasks) {
            if (task.getTitle().toLowerCase().contains(searchText)) {
                results.add(task);
            }
        }
        return results;
    }

    public ArrayList<Task> filterByCategory(String category) {
        ArrayList<Task> results = new ArrayList<>();
        if (category == null || category.trim().isEmpty()) {
            return results;
        }
        String normalized = category.trim().toLowerCase();
        for (Task task : tasks) {
            if (task.getCategory().toLowerCase().equals(normalized)) {
                results.add(task);
            }
        }
        return results;
    }

    public void listAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public int getCompletedTaskCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getTotalTaskCount() {
        return tasks.size();
    }

    public void printStatistics() {
        int total = getTotalTaskCount();
        int completed = getCompletedTaskCount();

        System.out.println("----- Statistics -----");
        System.out.println("Total tasks: " + total);
        System.out.println("Completed tasks: " + completed);
        System.out.println("Pending tasks: " + (total - completed));
    }

    public void sortByPriorityThenId() {
        tasks.sort(Comparator
                .comparingInt((Task task) -> priorityRank(task.getPriority()))
                .thenComparingInt(Task::getId));
    }

    public void sortByIdAscending() {
        tasks.sort(Comparator.comparingInt(Task::getId));
    }

    public void sortByCompletionThenPriority() {
        tasks.sort(Comparator
                .comparing(Task::isCompleted)
                .thenComparingInt((Task task) -> priorityRank(task.getPriority()))
                .thenComparingInt(Task::getId));
    }

    public void replaceAllTasks(ArrayList<Task> loadedTasks) {
        tasks.clear();
        tasks.addAll(loadedTasks);
        updateNextIdFromExistingTasks();
    }

    private Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    private void updateNextIdFromExistingTasks() {
        int maxId = 0;
        for (Task task : tasks) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        nextId = maxId + 1;
    }

    private int priorityRank(String priority) {
        if ("HIGH".equals(priority)) {
            return 1;
        }
        if ("MEDIUM".equals(priority)) {
            return 2;
        }
        return 3;
    }
}
