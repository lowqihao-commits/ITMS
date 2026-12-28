package entity;

public class FinalEvaluation {
    private int workPerformance;
    private int professionalism;
    private int communication;
    private String comment;

    public FinalEvaluation(int workPerformance, int professionalism,
                           int communication, String comment) {
        edit(workPerformance, professionalism, communication, comment);
    }

    public void edit(int workPerformance, int professionalism,
                     int communication, String comment) {
        // All three scores must be between 1 and 5.
        if (workPerformance < 1 || workPerformance > 5
                || professionalism < 1 || professionalism > 5
                || communication < 1 || communication > 5) {
            throw new IllegalArgumentException("Scores must be between 1 and 5.");
        }

        this.workPerformance = workPerformance;
        this.professionalism = professionalism;
        this.communication = communication;
        this.comment = comment;
    }

    public int getWorkPerformance() {
        return workPerformance;
    }

    public int getProfessionalism() {
        return professionalism;
    }

    public int getCommunication() {
        return communication;
    }

    public String getComment() {
        return comment;
    }
}
