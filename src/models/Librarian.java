package models;

public class Librarian {
    private int id;
    private String fullName;
    private String email;
    private String role;

    public Librarian() {
    }

    public Librarian(int id, String fullName,
                     String email, String role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public void updateEmail(String email) {
        this.email = email;
    }

    public void updateRole(String role) {
        this.role = role;
    }

    protected String getRoleDescription() {
        return "Должность библиотекаря: " + role;
    }

    void approveBookIssue() {
        System.out.println("Библиотекарь " + fullName +
                " подтвердил выдачу книги.");
    }

    private boolean hasValidEmail() {
        return email != null && email.contains("@");
    }

    @Override
    public String toString() {
        return "Librarian{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
