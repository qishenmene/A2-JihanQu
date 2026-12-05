package src;

import java.util.HashMap;
import java.util.HashSet;

/**
 * Manage the attractions and visitor statistics
 * of a theme park.
 */
public class Park{
    private final String name;

    private final HashMap<Integer, Attraction> attractions;

    /**
     * Creates a theme park.
     * 
     * @param name park name
     */
    public Park(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Park name cannot be empty.");
        }

        this.name = name.trim();

        this.attractions = new HashMap<>();
    }

        /**
         * Return the park name.
         */
        public String getName() {
            return name;
        }
    

        /**
         * Registers an attraction using its unique ID.
         * 
         * @param attraction attraction to register
         */
        public void registerAttraction(Attraction attraction) {
            if (attraction == null) {
                System.out.println("Cannot register a null attraction.");
                return;
            }

            int id = attraction.getId();
            if (attractions.containsKey(id)) {
                System.out.println("Registration refused: Attraction ID " + id + " already exists.");
                return;
            }

            attractions.put(id, attraction);

            System.out.println(attraction.getName() + " registered in " + name + " with ID " + id + ".");

        }


    /**
     * Finds an attraction directly by its ID.
     *
     * @param id attraction ID
     * @return matching attraction, or null if not found
     */
    public Attraction findAttraction(int id) {

        Attraction attraction = attractions.get(id);

        if (attraction == null) {

            System.out.println(
                    "Attraction ID " + id
                    + " was not found.");

        } else {

            System.out.println(
                    "Attraction ID " + id
                    + " found: "
                    + attraction.getName());
        }

        return attraction;
    }


        /**
         * Returns the number of registered attractions.
         * 
         * @return attraction count
         */
        public int getAttractionCount() {
            return attractions.size();
        }


    /**
     * Displays all registered attractions.
     */
    public void displayAttractions() {

        System.out.println(
                "\nREGISTERED ATTRACTIONS - " + name);

        System.out.println(
                "Total attractions: "
                + getAttractionCount());

        if (attractions.isEmpty()) {

            System.out.println(
                    "No attractions have been registered.");

            return;
        }

        for (Attraction attraction : attractions.values()) {
            System.out.println(attraction);
        }
    }



    /**
     * Calculates total visits across all attractions.
     *
     * @return total visit count
     */
    public int getTotalVisits() {

        int total = 0;

        for (Attraction attraction : attractions.values()) {

            total += attraction.getVisitCount();
        }

        return total;
    }


    /**
     * Collects unique visitors from all attraction
     * visit histories.
     *
     * @return set of unique visitors
     */
    public HashSet<Visitor> getUniqueVisitors() {

        HashSet<Visitor> uniqueVisitors =
                new HashSet<>();

        for (Attraction attraction : attractions.values()) {

            uniqueVisitors.addAll(
                    attraction.getVisitHistory());
        }

        return uniqueVisitors;
    }

        /**
         * Returns the number of distinct cisitors served
         * throughout the park.
         * 
         * @return unique visitor count
         */
        public int getUniqueVisitorCount() {
            return getUniqueVisitors().size();
        }


    /**
     * Displays all unique visitors served by the park.
     */
    public void displayUniqueVisitors() {

        System.out.println(
                "\nUNIQUE VISITORS - " + name);

        HashSet<Visitor> uniqueVisitors =
                getUniqueVisitors();

        for (Visitor visitor : uniqueVisitors) {

            System.out.println(visitor);
        }

        System.out.println(
                "Total unique visitors: "
                + uniqueVisitors.size());
    }




    /**
     * Displays visitor statistics for the entire park.
     */
    public void displayParkReport() {
        System.out.println("\nPARK REPORT - " + name);
        System.out.println("Total attractions: " + getAttractionCount());
        System.out.println("\nVISITS PER ATTRACTION");
        int totalVisits = getTotalVisits();
        System.out.println("\nTotal park visits: " + totalVisits);
        System.out.println("Total unique visitors: " + getUniqueVisitorCount());
    }
}