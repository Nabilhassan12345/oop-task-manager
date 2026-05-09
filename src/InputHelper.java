import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper() {
        scanner = new Scanner(System.in);
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String value = scanner.nextLine();
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a whole number.");
            } catch (Exception e) {
                System.out.println("Input error. Please try again.");
            }
        }
    }

    public int readIntInRange(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Value must be between " + min + " and " + max + ".");
        }
    }

    public String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String value = scanner.nextLine().trim();
                if (!value.isEmpty()) {
                    return value;
                }
                System.out.println("Input cannot be empty.");
            } catch (Exception e) {
                System.out.println("Input error. Please try again.");
            }
        }
    }

    public String readPriority(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String value = scanner.nextLine().trim().toUpperCase();
                if (value.equals("HIGH") || value.equals("MEDIUM") || value.equals("LOW")) {
                    return value;
                }
                System.out.println("Invalid priority. Use HIGH, MEDIUM, or LOW.");
            } catch (Exception e) {
                System.out.println("Input error. Please try again.");
            }
        }
    }

    public String readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String value = scanner.nextLine().trim().toLowerCase();
                if (value.equals("y") || value.equals("yes")) {
                    return "YES";
                }
                if (value.equals("n") || value.equals("no")) {
                    return "NO";
                }
                System.out.println("Please enter yes/y or no/n.");
            } catch (Exception e) {
                System.out.println("Input error. Please try again.");
            }
        }
    }
}
