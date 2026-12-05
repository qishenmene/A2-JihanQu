package src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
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
    private final Queue<Visitor> waitingQueue;
    private final ArrayList<Visitor> visitHistory;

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
        this.waitingQueue = new LinkedList<>();
        this.visitHistory = new ArrayList<>();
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
     * Adds a visitor to the end of the waiting line.
     *
     * @param visitor visitor joining the queue
     */
    public void addVisitor(Visitor visitor) {

        if (visitor == null) {
            System.out.println(
                    "Cannot add a null visitor to " + name);
            return;
        }

        waitingQueue.offer(visitor);

        System.out.println(
                visitor.getName()
                + " joined the waiting line for "
                + name + ".");
    }

    /**
     * Removes and returns the next waiting visitor.
     *
     * @return next visitor, or null if the queue is empty
     */
    public Visitor removeNextVisitor() {

        Visitor visitor = waitingQueue.poll();

        if (visitor == null) {
            System.out.println(
                    "The waiting line for "
                    + name + " is empty.");
            return null;
        }

        System.out.println(
                visitor.getName()
                + " removed from the waiting line for "
                + name + ".");

        return visitor;
    }

    /**
     * Returns the number of visitors currently waiting.
     *
     * @return waiting visitor count
     */
    public int getWaitingCount() {
        return waitingQueue.size();
    }

    /**
     * Checks whether the waiting line is empty.
     *
     * @return true if no visitors are waiting
     */
    public boolean isQueueEmpty() {
        return waitingQueue.isEmpty();
    }

    /**
     * Displays all waiting visitors in arrival order.
     */
    public void displayWaitingQueue() {

        System.out.println(
                "\nWAITING LINE - " + name);

        System.out.println(
                "Total waiting visitors: "
                + getWaitingCount());

        if (waitingQueue.isEmpty()) {
            System.out.println(
                    "No visitors are currently waiting.");
            return;
        }

        int position = 1;

        for (Visitor visitor : waitingQueue) {

            System.out.println(
                    position + ". " + visitor);

            position++;
        }
    }

    /**
     * Records a visitor who has been served.
     * Repeat visitors are allowed in the history.
     * 
     * @param visitor visitor who has been served
     */
    public void recordVisit(Visitor visitor) {
        if (visitor == null) {
            System.out.println("Cannot record a null visitor for " + name + ".");
            return;
        }

        visitHistory.add(visitor);
        System.out.println(visitor.getName() + " recorded in the visit history for " + name + ".");
    }

    /**
     * Checks whether a visitor appears in the history.
     * 
     * @param visitor visitor to search for
     * @param true if the visitor appears in the history
     */
    public boolean hasVisited(Visitor visitor) {
        boolean found = visitHistory.contains(visitor);

        System.out.println("Visitor history search for " + name + ": " + visitor + " - Found: " + found);
        return found;
    }


    /**
     * Returns the total number of recorded visits.
     *
     * @return total visits, including repeat visits
     */
    public int getVisitCount() {

        int count = visitHistory.size();

        System.out.println(
                "Total recorded visits for "
                + name + ": " + count);

        return count;
    }
    /**
    * Returns a copy of the attraction's visit history.
    *
    * @return copy of recorded visitor history
    */
   public ArrayList<Visitor> getVisitHistory() {
    return new ArrayList<>(visitHistory);
}


    /**
     * Display the visit history in its original order.
     */
    public void displayVisitHistory() {
        System.out.println("\nVISIT HISTORY - " + name);
        printHistory(visitHistory);
    }

    /**
     * Displays the visit history ordered by visitor age.
     */
    public void displayHistoryByAge() {
        ArrayList<Visitor> sortedHistory = new ArrayList<>(visitHistory);
        Collections.sort(sortedHistory);
        System.out.println("\nVISIT HISTORY SORTED BY AGE - " + name);
        printHistory(sortedHistory);
    }

    /**
     * Display the visit history ordered by visitor
     * name and ticket type
     */
    public void displayHistoryByNameAndTicket() {
        ArrayList<Visitor> sortedHistory = new ArrayList<>(visitHistory);
        Collections.sort(sortedHistory, new VisitorComparator());
        System.out.println("\nVISIT HISTORY SORTED BY NAME AND TICKET - " + name);
        printHistory(sortedHistory);
    }

    /**
     * Prints a collection of visitor records.
     * 
     * @param history visitor records to display
     */
    private void printHistory(ArrayList<Visitor> history) {
        System.out.println("Total recorded visits: " + history.size());

        if (history.isEmpty()) {
            System.out.println("No visits have been recorded.");
            return;
        }

        Iterator<Visitor> iterator = history.listIterator();

        int position = 1;

        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            System.out.println(position + ". " + visitor);
            position++;
        }
    }

    /**
     * Defines whether the attraction can run without visitors.
     *
     * @return true if an empty cycle is permitted
     */
    public abstract boolean allowsEmptyCycle();

    /**    (non-Javadoc)
     * Checks whether the attraction is avaliable
     * for operation.
     * 
     * @return true if the attraction is available
     */
    public boolean isAvailableForOperation() {
        return true;
    }

    /**    (non-Javadoc)
     * Runs one operating cycle of the attraction.
     * Visitors are transferred from the waitting queue
     * to the visit history according to the capacity.
     * 
     * @return number of visitors served in this cycle
     */
    public int runCycle() {
        System.out.println("\nAttempting to run a cycle for " + name + ".");

        //An operator is required for every attraction.
        if (!hasOperator()) {
            System.out.println("Cycle refused: No operator assigned.");
            return 0;
        }

        //Check whether the attraction is avaliable.
        if (!isAvailableForOperation()) {
            System.out.println("Cycle refused: Closed for inspection.");
            return 0;
        }

        //Rides cannot operate with an empty queue.
        if (isQueueEmpty() && !allowsEmptyCycle()) {
            System.out.println("Cycle refused: No waiting visitors.");
            return 0;
        }

        int servedCount = 0;

        //Serve visitors in FIFO order up to capacity.
        while (servedCount < capacity && !isQueueEmpty()) {
            Visitor visitor = removeNextVisitor();
            recordVisit(visitor);
            servedCount++;
            System.out.println(visitor.getName() + " served by " + name + ".");

        }

        //An empty show still counts as a cycle.
        cycleCount++;
        System.out.println(name + " completed cycle " + cycleCount + ".");
        System.out.println("Visitors served this cycle: " + servedCount);
        System.out.println("Remaining waiting visitors: " + getWaitingCount());
        return servedCount;
    }

    /**
     * Displays the current operating statistics
     * of the attraction.
     */
    public void displayOperatingStatus() {
        System.out.println("\nOPERATING STATUS - " + name);
        System.out.println("Completed cycles: " + cycleCount);
        System.out.println("Waiting visitors: " + getWaitingCount());
        getVisitCount();
    }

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
