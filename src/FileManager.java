import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    private static final String HEADER = "id|title|category|priority|completed";
    private static final String DELIMITER = "|";

    public static class SaveReport {
        private final boolean success;
        private final int savedCount;

        public SaveReport(boolean success, int savedCount) {
            this.success = success;
            this.savedCount = savedCount;
        }

        public boolean isSuccess() {
            return success;
        }

        public int getSavedCount() {
            return savedCount;
        }
    }

    public static class LoadReport {
        private final ArrayList<Task> tasks;
        private final int loadedCount;
        private final int skippedCount;
        private final boolean success;
        private final boolean fileExists;

        public LoadReport(ArrayList<Task> tasks, int loadedCount, int skippedCount, boolean success, boolean fileExists) {
            this.tasks = tasks;
            this.loadedCount = loadedCount;
            this.skippedCount = skippedCount;
            this.success = success;
            this.fileExists = fileExists;
        }

        public ArrayList<Task> getTasks() {
            return tasks;
        }

        public int getLoadedCount() {
            return loadedCount;
        }

        public int getSkippedCount() {
            return skippedCount;
        }

        public boolean isSuccess() {
            return success;
        }

        public boolean isFileExists() {
            return fileExists;
        }
    }

    public boolean saveTasks(String filePath, ArrayList<Task> tasks) {
        return saveTasksWithReport(filePath, tasks).isSuccess();
    }

    public SaveReport saveTasksWithReport(String filePath, ArrayList<Task> tasks) {
        createBackup(filePath);
        int savedCount = 0;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(HEADER);
            writer.newLine();
            for (Task task : tasks) {
                writer.write(serialize(task));
                writer.newLine();
                savedCount++;
            }
            return new SaveReport(true, savedCount);
        } catch (IOException e) {
            return new SaveReport(false, 0);
        }
    }

    public ArrayList<Task> loadTasks(String filePath) {
        return loadTasksWithReport(filePath).getTasks();
    }

    public LoadReport loadTasksWithReport(String filePath) {
        ArrayList<Task> loaded = new ArrayList<>();
        int skippedCount = 0;
        File file = new File(filePath);
        if (!file.exists()) {
            return new LoadReport(loaded, 0, 0, true, false);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    if (line.trim().equalsIgnoreCase(HEADER)) {
                        continue;
                    }
                }
                if (line.trim().isEmpty()) {
                    skippedCount++;
                    continue;
                }
                Task parsed = parse(line);
                if (parsed != null) {
                    loaded.add(parsed);
                } else {
                    skippedCount++;
                }
            }
        } catch (IOException ignored) {
            return new LoadReport(new ArrayList<>(), 0, 0, false, true);
        }

        return new LoadReport(loaded, loaded.size(), skippedCount, true, true);
    }

    private String serialize(Task task) {
        return task.getId() + DELIMITER
                + escape(task.getTitle()) + DELIMITER
                + escape(task.getCategory()) + DELIMITER
                + task.getPriority() + DELIMITER
                + task.isCompleted();
    }

    private Task parse(String line) {
        ArrayList<String> parts = splitEscaped(line);
        if (parts.size() != 5) {
            return null;
        }
        try {
            int id = Integer.parseInt(parts.get(0).trim());
            String title = unescape(parts.get(1));
            String category = unescape(parts.get(2));
            String priority = parts.get(3).trim().toUpperCase();
            boolean completed = Boolean.parseBoolean(parts.get(4).trim());
            return new Task(id, title, category, priority, completed);
        } catch (Exception e) {
            return null;
        }
    }

    private ArrayList<String> splitEscaped(String line) {
        ArrayList<String> parts = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean escaping = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (escaping) {
                current.append(c);
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
                current.append(c);
            } else if (c == '|') {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        parts.add(current.toString());
        return parts;
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace("|", "\\|");
    }

    private String unescape(String value) {
        StringBuilder result = new StringBuilder();
        boolean escaping = false;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (escaping) {
                result.append(c);
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
            } else {
                result.append(c);
            }
        }
        if (escaping) {
            result.append('\\');
        }
        return result.toString();
    }

    private void createBackup(String filePath) {
        File original = new File(filePath);
        if (!original.exists()) {
            return;
        }
        File backup = new File(filePath + ".bak");
        try (BufferedReader reader = new BufferedReader(new FileReader(original));
             BufferedWriter writer = new BufferedWriter(new FileWriter(backup))) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException ignored) {
            // Best effort backup; ignore failures.
        }
    }
}
