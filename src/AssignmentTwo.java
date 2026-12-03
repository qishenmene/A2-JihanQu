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
        //Part3 - The waiting line
        //Part4 - The visit history
        //Part5 - Operating an attraction
        //Part6 - Managing the park
        //Part7 - Backing up and restoring the park
        //Part8 - Running the park concurrently

        System.out.println("\n====================");
        System.out.println(" PROGRAM FINISHED");
        System.out.println("====================");
    }
}