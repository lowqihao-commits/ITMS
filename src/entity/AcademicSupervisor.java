package entity;

public class AcademicSupervisor extends User {
    public AcademicSupervisor(String id, String name) {
        super(id, name);
    }

    // Return the role for this user.
    @Override
    public String getRole() {
        return "Academic Supervisor";
    }
}
