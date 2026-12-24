package entity.application;

/** State pattern: what an Application can do depends on its current status. */
public interface ApplicationState {
    void approve(Application application);

    void reject(Application application);

    void cancel(Application application);

    String getName();
}
