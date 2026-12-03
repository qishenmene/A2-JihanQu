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
    @Override public String toString() {
        return "Staff [" + super.toString() + ", Role: " + role + "]";
    }
}