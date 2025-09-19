package project6;


import java.util.Scanner;

public class Metro {
    static int ticketCounter ; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean morePassengers = true;

        while (morePassengers) {
            
            System.out.print("Enter Passenger Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            
            System.out.println("Choose Transport: 1. Metro  2. Local Train  3. Bus");
            int choice = sc.nextInt();

            
            System.out.print("Enter Distance (in km): ");
            int distance = sc.nextInt();
            sc.nextLine(); 

            double fare = 0;
            String transportName ;

            switch (choice) {
                case 1 -> {
                    transportName = "Metro";
                    fare = distance * 5; 
                }
                case 2 -> {
                    transportName = "Local Train";
                    fare = distance * 3; 
                }
                case 3 -> {
                    transportName = "Bus";
                    fare = distance * 2; 
                }
                default -> {
                    System.out.println("Invalid Transport Choice!");
                    continue; 
                }
            }

            
            int ticketId = ++ticketCounter;

            
            System.out.println("\n===== Ticket Details =====");
            System.out.println("Ticket ID: " + ticketId);
            System.out.println("Passenger: " + name );
            System.out.println("Age:" +age);
            System.out.println("Transport: " + transportName);
            System.out.println("Distance: " + distance + " km");
            System.out.println("Fare: Rs. " + fare);

            
            System.out.print("\nAdd another passenger? (yes/no): ");
            String again = sc.nextLine().toLowerCase();
            morePassengers = again.equals("yes");
        }

        System.out.println("Thank you for using the Travel System!");
        sc.close();
    }
}