package entity;

public class Opportunity {
    private String id;
    private String position;
    private int capacity;
    private Company company;

    public Opportunity(String id, Company company, String position, int capacity) {
        this.id = id;
        edit(company, position, capacity);
    }

    public void edit(Company company, String position, int capacity) {
        this.company = company;
        this.position = position;
        this.capacity = capacity;
    }

    // Check if all available places are taken.
    public boolean isFull(int approvedCount) {
        return approvedCount >= capacity;
    }

    public String getId() {
        return id;
    }

    public String getPosition() {
        return position;
    }

    public int getCapacity() {
        return capacity;
    }

    public Company getCompany() {
        return company;
    }
}
