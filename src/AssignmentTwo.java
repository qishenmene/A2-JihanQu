package src;

import java.util.ArrayList;
import java.util.Collections;
/**
 * Main demonstration class for the Theme Park
 * Attraction and Visitor Management System.
 * 
 * PROG2004 Object Oriented Programming
 * Assessment2
 */

public class AssignmentTwo{


    public static void main(String[] args) {

        System.out.println("====================");
        System.out.println(" THEME PARK VISITOR MANAGEMENT SYSTEM");
        System.out.println(" PROG2004 - ASSESSMENT 2");
        System.out.println("====================");

        //Part1 - Modelling the park's people

        System.out.println("\nPART 1: MODELLING THE PARK'S PEOPLE");
        System.out.println("--------------------");

        // Create staff members.
        Staff staff1 = new Staff(1001, "Alex Morgan", 32, "Ride Operator");
        Staff staff2 = new Staff(1002, "Emily Wilson", 28, "Show Operator");
        Staff staff3 = new Staff(1003, "James Brown", 35);

        System.out.println("\nSTAFF MEMBERS");

        System.out.println(staff1);
        System.out.println(staff2);
        System.out.println(staff3);

        // Create visitors.
        Visitor visitor1 = new Visitor(2001, "Oliver Smith", 24, "VIP");
        Visitor visitor2 = new Visitor(2002, "Emma Johnson", 18, "Standard");
        Visitor visitor3 = new Visitor(2003, "Noah Williams", 35, "Premium");
        Visitor visitor4 = new Visitor(2004, "Sophia Davis", 21);
        Visitor visitor5 = new Visitor(2005, "Emma Johnson", 26, "VIP");

        ArrayList<Visitor> visitors = new ArrayList<>();

        visitors.add(visitor1);
        visitors.add(visitor2);
        visitors.add(visitor3);
        visitors.add(visitor4);
        visitors.add(visitor5);

        System.out.println("\nVISITORS - ORIGINAL ORDER");

        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }

        // Sort visitors using their natural age ordering.
        Collections.sort(visitors);

        System.out.println("\nVISITORS - SORTED BY AGE");

        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }
        
        // Demonstrate visitor identity.
        Visitor sameVisitor = new Visitor(2001, "Oliver Smith", 24, "VIP");
        System.out.println("\nVISITOR IDENTITY CHECK");
        System.out.println("Same visitor ID: " + visitor1.equals(sameVisitor));
        System.out.println("Different visitor ID: " + visitor1.equals(visitor2));

        // Demonstrate invalid data handling.
        System.out.println("\nINVALID DATA VALIDATION CHECK");
        try{
            new Visitor(2006, "Invalid Visitor", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid visitor rejected: " + e.getMessage());
        }

        System.out.println("\nPART 1 COMPLETED SUCCESSFULLY");


        //Part2 - Modelling the park's attractions
        

        System.out.println(
                "\nPART 2: MODELLING THE PARK'S ATTRACTIONS");
        System.out.println(
                "--------------------");

        // Create rides, shows and toilet facilities.
        Ride ride1 = new Ride(
                3001, "Roller Coaster", 3);

        Ride ride2 = new Ride(
                3002, "Ferris Wheel", 4);

        Show show1 = new Show(
                3003, "Magic Show", 5);

        Toilet toilet1 = new Toilet(
                4001, "Central Park Toilet");

        System.out.println("\nPARK FACILITIES");

        System.out.println(ride1);
        System.out.println(ride2);
        System.out.println(show1);
        System.out.println(toilet1);

        // Demonstrate operator assignment.
        System.out.println("\nOPERATOR ASSIGNMENT");

        ride1.assignOperator(staff1);
        show1.assignOperator(staff2);
        ride2.assignOperator(staff3);

        System.out.println(ride1);
        System.out.println(show1);

        // Demonstrate operator removal.
        System.out.println("\nOPERATOR REMOVAL");

        ride1.removeOperator();

        System.out.println(
                "Ride has operator: "
                + ride1.hasOperator());

        ride1.removeOperator();

        // Reassign the operator for later demonstrations.
        ride1.assignOperator(staff1);

        // Demonstrate different attraction rules.
        System.out.println("\nATTRACTION OPERATING RULES");

        Attraction[] attractions = {
            ride1, ride2, show1
        };

        for (Attraction attraction : attractions) {

            System.out.println(
                    attraction.getName()
                    + " allows empty cycle: "
                    + attraction.allowsEmptyCycle());
        }

        // Demonstrate safety inspections.
        System.out.println("\nSAFETY INSPECTIONS");

        staff3.performInspection(
                ride1, "Passed - equipment checked");

        staff3.performInspection(
                toilet1, "Passed - facility checked");

        // Display the recorded inspection outcomes.
        System.out.println("\nINSPECTION RESULTS");

        System.out.println(
                ride1.getName() + ": "
                + ride1.getInspectionResult());

        System.out.println(
                toilet1.getName() + ": "
                + toilet1.getInspectionResult());

        System.out.println(ride1);
        System.out.println(toilet1);

        // Demonstrate invalid facility data handling.
        System.out.println("\nFACILITY VALIDATION CHECK");

        try {

            new Ride(3004, "Invalid Ride", 0);

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Invalid attraction rejected: "
                    + e.getMessage());
        }

        System.out.println(
                "\nPART 2 COMPLETED SUCCESSFULLY");


        //Part3 - The waiting line

        System.out.println(
                "\nPART 3: THE WAITING LINE");
        System.out.println(
                "--------------------");

        // Create an attraction for the queue demonstration.
        Ride queueRide = new Ride(
                3101, "Adventure Coaster", 2);

        System.out.println("\nADDING VISITORS");

        // Add visitors in arrival order.
        queueRide.addVisitor(visitor1);
        queueRide.addVisitor(visitor2);
        queueRide.addVisitor(visitor3);
        queueRide.addVisitor(visitor4);
        queueRide.addVisitor(visitor5);

        // Display the original waiting line.
        queueRide.displayWaitingQueue();

        System.out.println(
                "\nREMOVING THE NEXT VISITOR");

        Visitor nextVisitor =
                queueRide.removeNextVisitor();

        System.out.println(
                "Next visitor removed: " + nextVisitor);

        // Display the queue after removing one visitor.
        queueRide.displayWaitingQueue();

        System.out.println(
                "\nREMOVING ALL REMAINING VISITORS");

        while (!queueRide.isQueueEmpty()) {
            queueRide.removeNextVisitor();
        }

        queueRide.displayWaitingQueue();

        // Demonstrate empty queue handling.
        System.out.println(
                "\nEMPTY QUEUE VALIDATION");

        queueRide.removeNextVisitor();

        // Demonstrate invalid visitor handling.
        System.out.println(
                "\nINVALID VISITOR VALIDATION");

        queueRide.addVisitor(null);

        System.out.println(
                "Final waiting count: "
                + queueRide.getWaitingCount());

        System.out.println(
                "\nPART 3 COMPLETED SUCCESSFULLY");

        //Part4 - The visit history
        System.out.println("\nPART 4: THE VISIT HISTORY");
        System.out.println("--------------------");

        //Creat an independent attraction for Part 4.
        Ride historyRide = new Ride(3201, "Thunder Coaster", 3);
        System.out.println("\nRECORDING VISITORS");

        //Record visitors in a non-sorted order.
        historyRide.recordVisit(visitor3);
        historyRide.recordVisit(visitor5);
        historyRide.recordVisit(visitor1);
        historyRide.recordVisit(visitor2);
        historyRide.recordVisit(visitor4);

        //Record a repeat visit.
        historyRide.recordVisit(visitor1);

        //Display the oeiginal visit history.
        historyRide.displayVisitHistory();

        System.out.println("\nVISITOR HISTORY SEARCH");

        //Search for an existing visitor.
        historyRide.hasVisited(visitor1);

        //Search using another object visitor.
        historyRide.hasVisited(visitor1);

        //Search using another object with the same ID.
        Visitor existingVisitor = new Visitor(2001, "Oliver smith", 24, "VIP");
        historyRide.hasVisited(existingVisitor);

        //Search for a visitor not in the history.
        Visitor newVisitor = new Visitor(2009, "Daniel Taylor", 30);
        historyRide.hasVisited(newVisitor);
        System.out.println("\nVISIT COUNT");
        historyRide.getVisitCount();

        //Display history using natural age ordering.
        historyRide.displayHistoryByAge();

        //Display history a custom comparator.
        historyRide.displayHistoryByNameAndTicket();

        //Confirm that sorting did not change the original.
        System.out.println("\nVERIFY ORIGINAL HISTORY ORDER");
        historyRide.displayVisitHistory();

        //Demonstrate invalid history record handling.
        System.out.println("\nINVALID HISTORY RECORD VALIDATION");
        historyRide.recordVisit(null);
        historyRide.getVisitCount();

        //Demonstrate an empty visit history.
        System.out.println("\nEMPTY HISTORY VALIDATION");
        Show emptyHistoryShow = new Show(3202, "Music Performance", 5);
        emptyHistoryShow.displayVisitHistory();
        System.out.println("\nPART 4 COMPLETED SUCCESSFULLY");

        //Part5 - Operating an attraction
        //Part6 - Managing the park

        System.out.println(
                "\nPART 6: MANAGING THE PARK");

        System.out.println(
                "--------------------");

        // Create a park for this demonstration.
        Park park = new Park("Wonderland Theme Park");

        // Create independent attractions.
        Ride parkRide1 = new Ride(
                3401, "Sky Coaster", 3);

        Ride parkRide2 = new Ride(
                3402, "Giant Wheel", 2);

        Show parkShow = new Show(
                3403, "Dream Show", 4);

        System.out.println(
                "\nREGISTERING ATTRACTIONS");

        park.registerAttraction(parkRide1);
        park.registerAttraction(parkRide2);
        park.registerAttraction(parkShow);

        park.displayAttractions();



        //Demonstrate duplicate ID validation.
        System.out.println("\nDUPLICATE ATTRACTION ID TEST");

        Ride duplicateRide = new Ride(3401, "Duplicate Ride", 2);
        park.registerAttraction(duplicateRide);
        System.out.println("Registered attraction count: " + park.getAttractionCount());

        //Demonstrate direct attraction lookup.

        System.out.println(
                "\nATTRACTION LOOKUP TEST");

        Attraction foundAttraction =
                park.findAttraction(3402);

        if (foundAttraction != null) {
            System.out.println(foundAttraction);
        }

        park.findAttraction(9999);


        //Assign operators.
        parkRide1.assignOperator(staff1);
        parkRide2.assignOperator(staff3);
        parkShow.assignOperator(staff2);

        System.out.println("\nOPERATING PARK ATTRACTIONS");

        //Sky Coaster serves four visits,
        //including a repeat visitor.
        parkRide1.addVisitor(visitor1);
        parkRide1.addVisitor(visitor2);
        parkRide1.addVisitor(visitor3);
        
        parkRide1.runCycle();
        
        parkRide1.addVisitor(visitor1);
        
        parkRide1.runCycle();


        //Giant Wheel serves two visitors.
        //Use a different object with the same visitor ID.
        Visitor repeatParkVisitor = new Visitor(2001, "Oliver Smith", 24, "VIP");

        parkRide2.addVisitor(repeatParkVisitor);
        parkRide2.addVisitor(visitor4);

        parkRide2.runCycle();

        //Dream Show serves two visitors.
        parkShow.addVisitor(visitor2);
        parkShow.addVisitor(visitor5);

        parkShow.runCycle();

        //Display individual attraction histories.
        System.out.println("\nATTRACTION VISIT HISTORIES");

        parkRide1.displayVisitHistory();
        parkRide2.displayVisitHistory();
        parkShow.displayVisitHistory();

        //Display park-wide statistics.
        park.displayParkReport();

        park.displayUniqueVisitors();

        // Demonstrate null registration handling.
        System.out.println("\nINVALID REGISTRATION TEST");
        park.registerAttraction(null);

        // Demonstrate empty park statistics.
         System.out.println("\nEMPTY PARK TEST");
         Park emptyPark = new Park("Empty Park");
         emptyPark.displayParkReport();
         System.out.println("\nPART 6 COMPLETED SUCCESSFULLY");



        //Part7 - Backing up and restoring the park
        //Part8 - Running the park concurrently

        System.out.println("\n====================");
        System.out.println(" PROGRAM FINISHED");
        System.out.println("====================");
    }
}

