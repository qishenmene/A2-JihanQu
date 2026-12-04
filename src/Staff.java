package src;

/**
 * Represents a staff member working at the theme park.
 */
public class Staff extends Person {
    private final String role;

    /**
     * Constructs a staff member with a specified role.
     * 
     * @param id staff identifier
     * @param name staff name
     * @param age staff age
     * @param role staff job role
     */
    public Staff(int id, String name, int age, String role) {
        super(id, name, age);

        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Staff role cannot be empty.");
        }
        this.role = role.trim();
    }

    /**
     * Constructs a staff member with a default role.
     */
    public Staff(int id, String name, int age) {
        this(id, name, age, "Attraction Operator");
    }
    public String getRole(){
        return role;
    }

    /**
     * Performs an inspection on any inspectable facility.
     *
     * @param facility facility to inspect
     * @param result inspection outcome
     */
    public void performInspection(
            Inspectable facility, String result) {

        if (facility == null) {
            System.out.println(
                "Cannot inspect a null facility.");
            return;
        }

        if (result == null || result.trim().isEmpty()) {
            System.out.println(
                "Inspection result cannot be empty.");
            return;
        }

        if (!facility.isOpen()) {
            System.out.println(
                facility.getName()
                + " is already under inspection.");
            return;
        }

        System.out.println(
                getName() + " is inspecting "
                + facility.getName() + ".");

        facility.startInspection();

        System.out.println(
                "Open during inspection: "
                + facility.isOpen());

        facility.finishInspection(result);

        System.out.println(
                "Open after inspection: "
                + facility.isOpen());
    }

    @Override public String toString() {
        return "Staff [" + super.toString() + ", Role: " + role + "]";
    }
}