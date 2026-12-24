package entity.application;

/** The first state. It is the only one that allows a change of status. */
public class PendingState implements ApplicationState {
    @Override
    public void approve(Application application) {
        application.setState(new ApprovedState());
    }

    @Override
    public void reject(Application application) {
        application.setState(new RejectedState());
    }

    @Override
    public void cancel(Application application) {
        application.setState(new CancelledState());
    }

    @Override
    public String getName() {
        return "Pending";
    }
}
