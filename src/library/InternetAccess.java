package library;

/**
 * Concrete implementation for InternetAccess resources.
 * Internet access sessions in the library are treated as borrowable resources.
 */
public class InternetAccess extends AbstractLibraryResource {

    private final int sessionDurationMinutes;

    public InternetAccess(String title, int sessionDurationMinutes) {
        super(title);
        this.sessionDurationMinutes = sessionDurationMinutes;
    }

    public int getSessionDurationMinutes() {
        return sessionDurationMinutes;
    }

    @Override
    public String getResourceType() {
        return "Internet Access";
    }
}
