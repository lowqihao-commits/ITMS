package entity;

public class CompanySupervisor extends User {
    private Company company;

    public CompanySupervisor(String id, String name, Company company) {
        super(id, name);
        this.company = company;
    }

    @Override
    public String getRole() {
        return "Company Supervisor";
    }

    // The supervisor belongs to this company.
    public Company getCompany() {
        return company;
    }
}
