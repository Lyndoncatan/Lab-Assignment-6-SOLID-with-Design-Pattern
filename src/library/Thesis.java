package library;

/**
 * Concrete implementation for Thesis resources.
 */
public class Thesis extends AbstractLibraryResource {

    private final String department;

    public Thesis(String title, String department) {
        super(title);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String getResourceType() {
        return "Thesis";
    }
}
