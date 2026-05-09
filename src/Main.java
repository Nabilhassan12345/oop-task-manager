import java.util.ArrayList;

public class Main {
    private static final String DATA_FILE = "tasks_data.txt";

    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();
        CategoryManager categoryManager = new CategoryManager();
        InputHelper inputHelper = new InputHelper();
        FileManager fileManager = new FileManager();

        loadTasksAtStartup(taskManager, fileManager);

        boolean running = true;
        while (running) {
            printMenu();
            int choice = inputHelper.readIntInRange("Enter your choice: ", 1, 12);
            running = handleMenuChoice(choice, taskManager, categoryManager, inputHelper, fileManager);
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("===== Task / To-Do Manager =====");
        System.out.println("1. Add task");
        System.out.println("2. List tasks");
        System.out.println("3. Delete task");
        System.out.println("4. Mark task completed");
        System.out.println("5. Search by title");
        System.out.println("6. Show statistics");
        System.out.println("7. Filter tasks by category");
        System.out.println("8. Update task");
        System.out.println("9. Sort tasks (priority then id)");
        System.out.println("10. Sort tasks (id ascending)");
        System.out.println("11. Save / Load options");
        System.out.println("12. Exit");
    }

    private static boolean handleMenuChoice(int choice, TaskManager taskManager,
                                            CategoryManager categoryManager, InputHelper inputHelper,
                                            FileManager fileManager) {
        switch (choice) {
            case 1:
                addTaskFlow(taskManager, categoryManager, inputHelper);
                return true;
            case 2:
                System.out.println("----- Task List -----");
                taskManager.listAllTasks();
                return true;
            case 3:
                deleteTaskFlow(taskManager, inputHelper);
                return true;
            case 4:
                markCompletedFlow(taskManager, inputHelper);
                return true;
            case 5:
                searchTaskFlow(taskManager, inputHelper);
                return true;
            case 6:
                taskManager.printStatistics();
                return true;
            case 7:
                filterByCategoryFlow(taskManager, categoryManager, inputHelper);
                return true;
            case 8:
                updateTaskFlow(taskManager, categoryManager, inputHelper);
                return true;
            case 9:
                taskManager.sortByPriorityThenId();
                System.out.println("Tasks sorted by priority then ID.");
                return true;
            case 10:
                taskManager.sortByIdAscending();
                System.out.println("Tasks sorted by ID.");
                return true;
            case 11:
                saveLoadMenuFlow(taskManager, fileManager, inputHelper);
                return true;
            case 12:
                exitWithSaveOption(taskManager, fileManager, inputHelper);
                System.out.println("Goodbye.");
                return false;
            default:
                return true;
        }
    }

    private static void addTaskFlow(TaskManager taskManager, CategoryManager categoryManager, InputHelper inputHelper) {
        String title = inputHelper.readNonEmptyString("Enter task title: ");

        categoryManager.displayCategories();
        int categoryChoice = inputHelper.readIntInRange(
                "Choose category number: ", 1, categoryManager.getCategories().length);
        String category = categoryManager.getCategoryByIndex(categoryChoice);

        String priority = inputHelper.readPriority("Enter priority (HIGH/MEDIUM/LOW): ");
        try {
            Task task = taskManager.addTask(title, category, priority);
            System.out.println("Task added: " + task);
        } catch (IllegalArgumentException e) {
            System.out.println("Task was not added: " + e.getMessage());
        }
    }

    private static void deleteTaskFlow(TaskManager taskManager, InputHelper inputHelper) {
        int id = inputHelper.readInt("Enter task ID to delete: ");
        if (taskManager.deleteTaskById(id)) {
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Task not found.");
        }
    }

    private static void markCompletedFlow(TaskManager taskManager, InputHelper inputHelper) {
        int id = inputHelper.readInt("Enter task ID to mark completed: ");
        if (taskManager.markTaskCompleted(id)) {
            System.out.println("Task marked as completed.");
        } else {
            System.out.println("Task not found or already completed.");
        }
    }

    private static void searchTaskFlow(TaskManager taskManager, InputHelper inputHelper) {
        String keyword = inputHelper.readNonEmptyString("Enter title keyword: ");
        ArrayList<Task> results = taskManager.searchByTitle(keyword);

        if (results.isEmpty()) {
            System.out.println("No matching tasks found.");
            return;
        }

        System.out.println("----- Search Results -----");
        for (Task task : results) {
            System.out.println(task);
        }
    }

    private static void filterByCategoryFlow(TaskManager taskManager, CategoryManager categoryManager, InputHelper inputHelper) {
        categoryManager.displayCategories();
        int categoryChoice = inputHelper.readIntInRange(
                "Choose category number: ", 1, categoryManager.getCategories().length);
        String category = categoryManager.getCategoryByIndex(categoryChoice);

        ArrayList<Task> results = taskManager.filterByCategory(category);
        if (results.isEmpty()) {
            System.out.println("No tasks found in category: " + category);
            return;
        }

        System.out.println("----- Category Results: " + category + " -----");
        for (Task task : results) {
            System.out.println(task);
        }
    }

    private static void updateTaskFlow(TaskManager taskManager, CategoryManager categoryManager, InputHelper inputHelper) {
        int id = inputHelper.readInt("Enter task ID to update: ");
        String title = inputHelper.readNonEmptyString("Enter new title: ");
        categoryManager.displayCategories();
        int categoryChoice = inputHelper.readIntInRange(
                "Choose new category number: ", 1, categoryManager.getCategories().length);
        String category = categoryManager.getCategoryByIndex(categoryChoice);
        String priority = inputHelper.readPriority("Enter new priority (HIGH/MEDIUM/LOW): ");

        try {
            boolean updated = taskManager.updateTaskById(id, title, category, priority);
            if (updated) {
                System.out.println("Task updated successfully.");
            } else {
                System.out.println("Task not found.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Task update failed: " + e.getMessage());
        }
    }

    private static void saveLoadMenuFlow(TaskManager taskManager, FileManager fileManager, InputHelper inputHelper) {
        System.out.println("1. Save tasks now");
        System.out.println("2. Load tasks now");
        System.out.println("3. Cancel");
        int option = inputHelper.readIntInRange("Choose an option: ", 1, 3);
        if (option == 1) {
            saveTasksFlow(taskManager, fileManager);
        } else if (option == 2) {
            loadTasksFlow(taskManager, fileManager, inputHelper);
        } else {
            System.out.println("No action taken.");
        }
    }

    private static void saveTasksFlow(TaskManager taskManager, FileManager fileManager) {
        FileManager.SaveReport report = fileManager.saveTasksWithReport(DATA_FILE, taskManager.getTasks());
        if (report.isSuccess()) {
            System.out.println("Saved " + report.getSavedCount() + " task(s) to " + DATA_FILE + ".");
            System.out.println("Backup file: " + DATA_FILE + ".bak (if previous file existed).");
        } else {
            System.out.println("Could not save tasks. Please check file permissions.");
        }
    }

    private static void loadTasksFlow(TaskManager taskManager, FileManager fileManager, InputHelper inputHelper) {
        if (taskManager.getTotalTaskCount() > 0) {
            String confirm = inputHelper.readYesNo("Loading will replace current tasks. Continue? (yes/no): ");
            if ("NO".equals(confirm)) {
                System.out.println("Load canceled.");
                return;
            }
        }
        FileManager.LoadReport report = fileManager.loadTasksWithReport(DATA_FILE);
        if (!report.isFileExists()) {
            System.out.println("No existing data file found. Starting with empty list.");
            return;
        }
        if (!report.isSuccess()) {
            System.out.println("Could not load tasks due to file read error.");
            return;
        }
        taskManager.replaceAllTasks(report.getTasks());
        System.out.println("Loaded " + report.getLoadedCount() + " task(s) from " + DATA_FILE + ".");
        if (report.getSkippedCount() > 0) {
            System.out.println("Skipped " + report.getSkippedCount() + " invalid record(s).");
        }
    }

    private static void loadTasksAtStartup(TaskManager taskManager, FileManager fileManager) {
        FileManager.LoadReport report = fileManager.loadTasksWithReport(DATA_FILE);
        if (!report.isFileExists() || !report.isSuccess()) {
            return;
        }
        if (!report.getTasks().isEmpty()) {
            taskManager.replaceAllTasks(report.getTasks());
            System.out.println("Startup: loaded " + report.getLoadedCount() + " task(s) from " + DATA_FILE + ".");
        }
        if (report.getSkippedCount() > 0) {
            System.out.println("Startup: skipped " + report.getSkippedCount() + " invalid record(s).");
        }
    }

    private static void exitWithSaveOption(TaskManager taskManager, FileManager fileManager, InputHelper inputHelper) {
        if (taskManager.getTotalTaskCount() == 0) {
            return;
        }
        String answer = inputHelper.readYesNo("Save tasks before exit? (yes/no): ");
        if ("YES".equals(answer)) {
            saveTasksFlow(taskManager, fileManager);
        }
    }
}
