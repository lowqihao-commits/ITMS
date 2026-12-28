package entity;

public class Coordinator extends User {
    public Coordinator(String id, String name) {
        super(id, name);
    }

    // Return the role for this user.
    @Override
    public String getRole() {
        return "Coordinator";
    }
}
