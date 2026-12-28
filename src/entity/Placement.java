package entity;

import entity.application.Application;
import java.util.ArrayList;
import java.util.List;

public class Placement {
    private Application application;
    private AcademicSupervisor academicSupervisor;
    private CompanySupervisor companySupervisor;
    private List<WeeklyReport> reports;
    private FinalEvaluation evaluation;

    public Placement(Application application) {
        this.application = application;
        this.reports = new ArrayList<>();
        // Supervisors and evaluation will be added later.
    }

    public void assignAcademicSupervisor(AcademicSupervisor supervisor) {
        this.academicSupervisor = supervisor;
    }

    public void recordCompanySupervisor(CompanySupervisor supervisor) {
        this.companySupervisor = supervisor;
    }

    public void addReport(WeeklyReport report) {
        reports.add(report);
    }

    // Start from the last report to find the newest version.
    public WeeklyReport findLatestReport(int weekNumber) {
        for (int i = reports.size() - 1; i >= 0; i--) {
            if (reports.get(i).getWeekNumber() == weekNumber) {
                return reports.get(i);
            }
        }
        return null;
    }

    public void addEvaluation(FinalEvaluation evaluation) {
        this.evaluation = evaluation;
    }

    public boolean hasEvaluation() {
        return evaluation != null;
    }

    public CompanySupervisor getCompanySupervisor() {
        return companySupervisor;
    }

    public Application getApplication() {
        return application;
    }

    public AcademicSupervisor getAcademicSupervisor() {
        return academicSupervisor;
    }

    public List<WeeklyReport> getReports() {
        return reports;
    }

    public FinalEvaluation getEvaluation() {
        return evaluation;
    }
}
