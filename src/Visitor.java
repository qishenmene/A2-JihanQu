package src;

/**
 * Represents a visitor attending the theme park.
 * Visitors can be ordered naturally by age.
 */
public class Visitor extends Person
        implements Comparable<Visitor> {

    private final String ticketType;

    /**
     * Constructs a visitor with a specified ticket type.
     *
     * @param id visitor identifier
     * @param name visitor name
     * @param age visitor age
     * @param ticketType type of admission ticket
     */
    public Visitor(int id, String name, int age,
                   String ticketType) {

        super(id, name, age);

        if (ticketType == null
                || ticketType.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "Ticket type cannot be empty.");
        }

        this.ticketType = ticketType.trim();
    }

    /**
     * Constructs a visitor with a standard ticket.
     */
    public Visitor(int id, String name, int age) {
        this(id, name, age, "Standard");
    }

    public String getTicketType() {
        return ticketType;
    }

    /**
     * Orders visitors according to their age.
     */
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(
                getAge(), other.getAge());
    }

    /**
     * Identifies visitors using their unique IDs.
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Visitor)) {
            return false;
        }

        Visitor other = (Visitor) obj;

        return getId() == other.getId();
    }

    /**
     * Returns a hash code consistent with equals().
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(getId());
    }

    @Override
    public String toString() {
        return "Visitor [" + super.toString()
                + ", Ticket Type: " + ticketType + "]";
    }
}