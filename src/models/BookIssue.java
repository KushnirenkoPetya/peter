package models;

public class BookIssue {
    private int id;
    private int readerId;
    private int bookId;
    private String issueDate;
    private String returnDate;
    private String status;

    public BookIssue() {
    }

    public BookIssue(int id, int readerId, int bookId,
                     String issueDate, String returnDate,
                     String status) {
        this.id = id;
        this.readerId = readerId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getReaderId() {
        return readerId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getIssueDate() {
        return issueDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String getStatus() {
        return status;
    }

    public void extendReturnDate(String newReturnDate) {
        if ("Issued".equals(status)) {
            returnDate = newReturnDate;
        }
    }

    public void returnBook() {
        status = "Returned";
    }

    void closeIssue() {
        status = "Closed";
    }

    private boolean isIssued() {
        return "Issued".equals(status);
    }

    @Override
    public String toString() {
        return "BookIssue{" +
                "id=" + id +
                ", readerId=" + readerId +
                ", bookId=" + bookId +
                ", issueDate='" + issueDate + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
