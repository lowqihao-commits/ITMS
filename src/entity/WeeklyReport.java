package entity;

public class WeeklyReport {
    private int weekNumber;
    private String activitySummary;
    private String reviewStatus;
    private String feedbackNote;
    //Use Integer as scoring individual reports is optional. (Integer value can be null while int cannot)
    private Integer score;
    private boolean isRevision;

    public WeeklyReport(int weekNumber, String activitySummary, boolean isRevision) {
        this.weekNumber = weekNumber;
        this.activitySummary = activitySummary;
        this.isRevision = isRevision;

        // A new report has not been reviewed or scored yet.
        this.reviewStatus = "Pending";
        this.feedbackNote = "";
        this.score = null;
    }

    public WeeklyReport(int weekNumber, String activitySummary) {
        this(weekNumber, activitySummary, false);
    }

    public void mark(String status) {
        this.reviewStatus = status;
    }

    public void addFeedback(String note) {
        this.feedbackNote = note;
    }

    public void giveScore(int score) {
        this.score = score;
    }

    // Check if the student needs to submit the report again.
    public boolean needsRevision() {
        return "Revision Required".equals(reviewStatus);
    }

    public int getWeekNumber() {
        return weekNumber;
    }

    public String getActivitySummary() {
        return activitySummary;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public String getFeedbackNote() {
        return feedbackNote;
    }

    public Integer getScore() {
        return score;
    }

    public boolean isRevision() {
        return isRevision;
    }
}
