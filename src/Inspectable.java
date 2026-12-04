
package src;

/**
 * Defines the common behaviour of facilities
 * that require safety inspections.
 */
public interface Inspectable {

    /**
     * Returns the name of the inspectable facility.
     *
     * @return facility name
     */
    String getName();

    /**
     * Starts an inspection and closes the facility.
     */
    void startInspection();

    /**
     * Records the inspection outcome and ends the inspection.
     *
     * @param result inspection outcome
     */
    void finishInspection(String result);

    /**
     * Checks whether the facility is currently open.
     *
     * @return true if the facility is open
     */
    boolean isOpen();

    /**
     * Returns the most recent inspection result.
     *
     * @return recorded inspection result
     */
    String getInspectionResult();
}
