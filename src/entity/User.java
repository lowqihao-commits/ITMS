package entity;

public abstract class User {
    private String id;
    private String name;

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Each type of user has its own role.
    public abstract String getRole();

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
