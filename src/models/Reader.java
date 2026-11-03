package models;

public class Reader {
    private int id;
    private String fullName;
    private String phone;
    private String email;

    public Reader() {
    }

    public Reader(int id, String fullName, String phone, String email) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void updateContactInfo(String phone, String email) {
        this.phone = phone;
        this.email = email;
    }

    protected void changeReaderName(String fullName) {
        this.fullName = fullName;
    }

    void displayReaderInfo() {
        System.out.println(toString());
    }

    private boolean isValidEmail() {
        return email != null && email.contains("@");
    }

    @Override
    public String toString() {
        return "Reader{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
