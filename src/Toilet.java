package src;
/**
 * Represents a toilet facility that requires inspection.
 */
public class Toilet implements Inspectable {

    private final int id;
    private final String name;
    private boolean open;
    private String inspectionResult;

    /**
     * Constructs a toilet facility.
     * 
     * @param id facility identifier
     * @param name facility name
     */
    public Toilet(int id, String name) {

        if(id <= 0) {
            throw new IllegalArgumentException("Toilet ID must be positive.");
        }

        if(name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet name cannot be empty.");
        }

        this.id = id;
        this.name = name.trim();
        this.open = true;
        this.inspectionResult = "Not inspected";
    }

    public int getId() {
        return id;
    }
    @Override public String getName() {
        return name;
    }

    @Override
    public void startInspection() {

        if (!open) {
            System.out.println(name + " is already under inspection. ");
            return;
        }

        open = false;

        System.out.println(name + " closed for inspection.");
    }
    @Override 
    public void finishInspection(String result) {

        if (open) {
            System.out.println(
                "No active inspection for " + name);
            return;
        }

         if (result == null || result.trim().isEmpty()) {
            System.out.println(
                "Inspection result cannot be empty.");
            return;
        }

        inspectionResult = result.trim();
        open = true;
        System.out.println(name + " inspection result: " + inspectionResult);
        System.out.println(name + " reopened.");
    }

    @Override 
    public boolean isOpen() {
        return open;
    }

    @Override 
    public String getInspectionResult() {
        return inspectionResult;
    }

    @Override 
    public String toString() {

        return "Toilet [ID: " + id + ", Name: " + name + ", Open: " + open + ", Inspection: " + inspectionResult + "]";
    }

}
