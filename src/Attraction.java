package src;
/**
 * Represents an attraction in the theme park.
 * Provides common properties and behaviour for rides and shows.
 */
public abstract class Attraction {
    
    private final int id;
    private final String name;
    private final int capacity;
    private Staff operator;
    private int cycleCount;

    /**
     *  Constructs an attracton with validated information.
     * 
     * @param id unique attraction identifier
     * @param name attraction name
     * @param capacity maximum visitors per cycle
     */
    public Attraction(int id, String name, int capacity) {

        if (id <= 0) {
            throw new IllegalArgumentException("Attraction ID must be positive.");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name cannot be empty.");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }

        this.id = id;
        this.name = name.trim();
        this.capacity = capacity;
        this.operator = null;
        this.cycleCount = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public Staff fetOperator() {
        return operator;
    }

    public int getCycleCount() {
        return cycleCount;
    }

    /**
     * Assigns a staff member to operate this attraction.
     * 
     * @param operator assigned staff member
     */
    public void assignOperator(Staff operator) {
        if (operator == null) {
            System.out.println("Cannot assign a null operator.");
            return;
        }

        this.operator = operator;
        System.out.println(operator.getName()  +  " assigned to " + name + ".");
    }

    /**
     *  Removes the current operator.
     */

     public void removeOperator() {

        if (operator == null) {
            System.out.println(
                name + " has no operator to remove.");
            return;
        }

        System.out.println(
                operator.getName()
                + " removed from " + name + ".");

        operator = null;
    }

        /**
     * Checks whether an operator is assigned.
     *
     * @return true if an operator is available
     */
    public boolean hasOperator() {
        return operator != null;
    }

        /**
     * Defines whether the attraction can run without visitors.
     *
     * @return true if an empty cycle is permitted
     */
    public abstract boolean allowsEmptyCycle();

    @Override
    public String toString() {

        String operatorName = "None";

        if (operator != null) {
            operatorName = operator.getName();
        }

        return "ID: " + id
                + ", Name: " + name
                + ", Capacity: " + capacity
                + ", Operator: " + operatorName
                + ", Cycles: " + cycleCount;
    }


}
