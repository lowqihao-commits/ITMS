package entity;

import java.util.ArrayList;
import java.util.List;
import entity.application.Application;

public class InMemoryDatabase {
    private List<User> users;
    private List<Placement> placements;
    private List<Application> applications;
    private List<Opportunity> opportunities;
    private List<Company> companies;

    // constructor, create new list for every private fields
    public InMemoryDatabase() {
        this.users = new ArrayList<>();
        this.placements = new ArrayList<>();
        this.applications = new ArrayList<>();
        this.opportunities = new ArrayList<>();
        this.companies = new ArrayList<>();
    }

    // setter for private field (add) except users, users use presert sample data
    // users
    public void addCompany(Company company) {
        companies.add(company);
    }

    public void addOpportunity(Opportunity opportunity) {
        opportunities.add(opportunity);
    }

    public void addApplication(Application application) {
        applications.add(application);
    }

    public void addPlacement(Placement placement) {
        placements.add(placement);
    }

    // getter for provate field lists
    public List<Company> getCompanies() {
        return companies;
    }

    public List<Placement> getPlacements() {
        return placements;
    }

    public List<Opportunity> getOpportunities() {
        return opportunities;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public List<User> getUsers() {
        return users;
    }

    // to find particular user with its id
    public User findUser(String id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    // to find particular placement
    public Placement findPlacement(Student student) {
        for (Placement placement : placements) {
            if (placement.getApplication().getStudent().equals(student)) {
                return placement;
            }
        }
        return null;
    }

    // To count total number of approved application on particular opportunoty
    public int countApproved(Opportunity opportunity) {
        int count = 0;
        for (Application application : applications) {
            if (application.getOpportunity() == opportunity && application.getStatus().equals("Approved")) {
                count++;
            }
        }
        return count;
    }

    // The sample data is hardcoded
    public void loadSampleData() {
        // 1. companies
        Company alpha = new Company("C001", "Alpha Tech");
        Company beta = new Company("C002", "Beta Solutions");
        addCompany(alpha);
        addCompany(beta);

        // 2. users (sample accounts)
        Student student1 = new Student("S001", "Qihao");
        Student student2 = new Student("S002", "Vincent");
        Student student3 = new Student("S003", "Soon Foong");
        Student student4 = new Student("S004", "Ivan");
        Coordinator coordinator = new Coordinator("CO001", "Kamal Shahid");
        AcademicSupervisor academic1 = new AcademicSupervisor("AS001", "Dr Lim");
        AcademicSupervisor academic2 = new AcademicSupervisor("AS002", "Dr Siti");
        CompanySupervisor industry1 = new CompanySupervisor("CS001", "Gopal", alpha);
        CompanySupervisor industry2 = new CompanySupervisor("CS002", "Hana", beta);
        users.add(student1);
        users.add(student2);
        users.add(student3);
        users.add(student4);
        users.add(coordinator);
        users.add(academic1);
        users.add(academic2);
        users.add(industry1);
        users.add(industry2);

        // 3. opportunities (id, company, position, capacity)
        Opportunity developer = new Opportunity("O001", alpha, "Software Developer Intern", 1);
        Opportunity analyst = new Opportunity("O002", alpha, "Data Analyst Intern", 2);
        Opportunity network = new Opportunity("O003", beta, "Network Intern", 2);
        addOpportunity(developer);
        addOpportunity(analyst);
        addOpportunity(network);

        // 4. applications (every new application starts as Pending)
        Application application1 = new Application("A001", student3, developer);
        Application application2 = new Application("A002", student2, analyst);
        Application application3 = new Application("A003", student2, network);
        Application application4 = new Application("A004", student4, developer);
        addApplication(application1);
        addApplication(application2);
        addApplication(application3);
        addApplication(application4);

        // 5. student3 is approved, so developer (capacity 1) is now full
        application1.approve();
        Placement placement = new Placement(application1);
        placement.assignAcademicSupervisor(academic1);
        placement.recordCompanySupervisor(industry1);
        addPlacement(placement);

        // 6. weekly reports of student3: week 1 reviewed, week 2 still Pending
        WeeklyReport week1 = new WeeklyReport(1, "Set up the project and met the team.", false);
        week1.mark("Reviewed");
        week1.addFeedback("Good start.");
        WeeklyReport week2 = new WeeklyReport(2, "Built the login page.", false);
        placement.addReport(week1);
        placement.addReport(week2);
    }
}
