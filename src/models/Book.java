package models;

public class Book {
    private int id;
    private String title;
    private String author;
    private int year;
    private int categoryId;
    private String status;

    public Book() {
    }

    public Book(int id, String title, String author,
                int year, int categoryId, String status) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.categoryId = categoryId;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public String getStatus() {
        return status;
    }

    public void updateInformation(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    void markAsIssued() {
        status = "Issued";
    }

    void markAsAvailable() {
        status = "Available";
    }

    private boolean hasValidYear() {
        return year > 0;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", year=" + year +
                ", categoryId=" + categoryId +
                ", status='" + status + '\'' +
                '}';
    }
}