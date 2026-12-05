
package src;

/**
 * Represents a ride that requires visitors,
 * an operator and safety inspections.
 */
public class Ride extends Attraction implements Inspectable {

    private boolean open;
    private String inspectionResult;

    /**
     * Constructs a ride.
     *
     * @param id ride identifier
     * @param name ride name
     * @param capacity maximum visitors per cycle
     */
    public Ride(int id, String name, int capacity) {

        super(id, name, capacity);

        this.open = true;
        this.inspectionResult = "Not inspected";
    }

    /**
     * Rides cannot run an empty cycle.
     */
    @Override
    public boolean allowsEmptyCycle() {
        return false;
    }

    /**
     * Checks whrther the ride is available for operation.
     * A ride cannot operate during an inspection.
     * 
     * @return true if the ride is open
     */
    @Override
    public boolean isAvailableForOperation() {
        return isOpen();
    }

    @Override
    public void startInspection() {

        if (!open) {
            System.out.println(
                getName() + " is already under inspection.");
            return;
        }

        open = false;

        System.out.println(
                getName() + " closed for inspection.");
    }

    @Override
    public void finishInspection(String result) {

        if (open) {
            System.out.println(
                "No active inspection for " + getName());
            return;
        }

        if (result == null || result.trim().isEmpty()) {
            System.out.println(
                "Inspection result cannot be empty.");
            return;
        }

        inspectionResult = result.trim();
        open = true;

        System.out.println(
                getName() + " inspection result: "
                + inspectionResult);

        System.out.println(
                getName() + " reopened.");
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

        return "Ride [" + super.toString()
                + ", Open: " + open
                + ", Inspection: "
                + inspectionResult + "]";
    }
}
