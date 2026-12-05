package src;

import java.util.Comparator;

/**
 * Compares visitors by name and then by ticket type.
 */
public class VisitorComparator implements Comparator<Visitor> {
    /**
     * Compares two visitors using their names.
     * If the name are equal, compares their ticket type.
     * 
     * @param first first visitor
     * @param second second visitor
     * @return comparison result
     */
    @Override 
    public int compare(Visitor first, Visitor second) {
        int nameComparison = first.getName().compareToIgnoreCase(second.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }

        return first.getTicketType().compareToIgnoreCase(second.getTicketType());
    }
}