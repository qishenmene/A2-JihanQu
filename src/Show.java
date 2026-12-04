package src;

/**
 * Represents a live show in the theme park.
 * A show may operate even without waiting visitors.
 */
public class Show extends Attraction {
    
    /**
     * Constructs a show.
     * 
     * @param id show identifier
     *  @param name show name
     * @param capacity maximum audience per cycle
     */
    public Show(int id, String name, int capacity) {
        super(id, name, capacity);
    }

    /**
     * Shows are permitted to run empty performances.
     */
    @Override 
    public boolean allowsEmptyCycle() {
        return true;
    }

    @Override 
    public String toString() {
        return "Show [" + super.toString() + "]";
    }
}