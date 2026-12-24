package entity.application;

/** Final state: an approved application cannot change again. */
public class ApprovedState implements ApplicationState {
    @Override
    public void approve(Application application) {
        throw new IllegalStateException("Only a Pending application can be approved");
    }

    @Override
    public void reject(Application application) {
        throw new IllegalStateException("Only a Pending application can be rejected");
    }

    @Override
    public void cancel(Application application) {
        throw new IllegalStateException("Only a Pending application can be cancelled");
    }

    @Override
    public String getName() {
        return "Approved";
    }
}
