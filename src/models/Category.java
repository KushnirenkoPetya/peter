package models;

public class Category {
    private int id;
    private String name;
    private String description;

    public Category() {
    }

    public Category(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void renameCategory(String name) {
        this.name = name;
    }

    public void updateDescription(String description) {
        this.description = description;
    }

    void displayCategoryInfo() {
        System.out.println(toString());
    }

    private boolean isValidName() {
        return name != null && !name.isBlank();
    }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
