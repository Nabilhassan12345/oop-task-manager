public class CategoryManager {
    private String[] categories;

    public CategoryManager() {
        categories = new String[] {"Work", "Study", "Personal", "Health", "Shopping"};
    }

    public String[] getCategories() {
        return categories.clone();
    }

    public void setCategories(String[] categories) {
        if (categories == null || categories.length == 0) {
            throw new IllegalArgumentException("Categories cannot be empty.");
        }
        this.categories = categories.clone();
    }

    public void displayCategories() {
        System.out.println("Available categories:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }
    }

    public String getCategoryByIndex(int index) {
        if (index < 1 || index > categories.length) {
            return null;
        }
        return categories[index - 1];
    }

    public boolean isValidCategory(String category) {
        if (category == null) {
            return false;
        }
        String normalized = category.trim().toLowerCase();
        for (String current : categories) {
            if (current.toLowerCase().equals(normalized)) {
                return true;
            }
        }
        return false;
    }
}
