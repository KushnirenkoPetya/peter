package models;

public class SeniorLibrarian extends Librarian {

    private int authorizationLevel;

    public SeniorLibrarian(int id, String fullName,
                           String email, String role,
                           int authorizationLevel) {
        super(id, fullName, email, role);
        this.authorizationLevel = authorizationLevel;
    }

    public int getAuthorizationLevel() {
        return authorizationLevel;
    }

    public void setAuthorizationLevel(int authorizationLevel) {
        if (authorizationLevel >= 1 && authorizationLevel <= 5) {
            this.authorizationLevel = authorizationLevel;
        }
    }

    public void displaySeniorInfo() {
        System.out.println(getRoleDescription());
        System.out.println("Уровень доступа: " + authorizationLevel);
    }

    @Override
    public String toString() {
        return "SeniorLibrarian{" +
                "authorizationLevel=" + authorizationLevel +
                ", fullName='" + getFullName() + '\'' +
                '}';
    }
}