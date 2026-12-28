package entity;

public class Student extends User {
    public Student(String id, String name) {
        super(id, name);
    }

    // Return the role for this user.
    @Override
    public String getRole() {
        return "Student";
    }
}
