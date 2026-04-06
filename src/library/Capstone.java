package library;

/**
 * Concrete implementation for Capstone resources.
 */
public class Capstone extends AbstractLibraryResource {

    private final String programName;

    public Capstone(String title, String programName) {
        super(title);
        this.programName = programName;
    }

    public String getProgramName() {
        return programName;
    }

    @Override
    public String getResourceType() {
        return "Capstone";
    }
}
