package entity.application;

import entity.Opportunity;
import entity.Student;

/** A student's application for one opportunity (the Context of the State pattern). */
public class Application {
    private String id;
    private Student student;
    private Opportunity opportunity;
    private ApplicationState state;

    public Application(String id, Student student, Opportunity opportunity) {
        this.id = id;
        this.student = student;
        this.opportunity = opportunity;
        this.state = new PendingState();
    }

    public void approve() {
        state.approve(this);
    }

    public void reject() {
        state.reject(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public String getStatus() {
        return state.getName();
    }

    public Opportunity getOpportunity() {
        return opportunity;
    }

    public void setState(ApplicationState state) {
        this.state = state;
    }

    public String getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }
}
