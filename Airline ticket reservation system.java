// AIRLINE TICKET RESERVATION SYSTEM
import java.util.Scanner;

public class AirlineReservation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Flight data
        String[] flightName = {"Air India", "IndiGo", "SpiceJet"};
        String[] source = {"Mumbai", "Pune", "Delhi"};
        String[] destination = {"Delhi", "Bangalore", "Goa"};
        int[] availableSeats = {5, 4, 6};
        int[] ticketPrice = {4500, 3500, 4000};

        int choice;

        do {
            System.out.println("\n===== AIRLINE TICKET RESERVATION SYSTEM =====");
            System.out.println("1. Show Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Available Flights ---");
                    for (int i = 0; i < flightName.length; i++) {
                        System.out.println((i + 1) + ". " + flightName[i]
                                + " | " + source[i] + " -> " + destination[i]
                                + " | Price: Rs." + ticketPrice[i]
                                + " | Seats: " + availableSeats[i]);
                    }
                    break;

                case 2:
                    System.out.print("Select Flight Number to book: ");
                    int bookChoice = sc.nextInt() - 1;

                    if (bookChoice >= 0 && bookChoice < flightName.length) {
                        System.out.print("Enter number of tickets: ");
                        int tickets = sc.nextInt();

                        if (tickets > 0 && tickets <= availableSeats[bookChoice]) {
                            availableSeats[bookChoice] -= tickets;
                            int total = tickets * ticketPrice[bookChoice];
                            System.out.println("Ticket booked successfully!");
                            System.out.println("Flight: " + flightName[bookChoice]);
                            System.out.println("Tickets: " + tickets);
                            System.out.println("Total Amount: Rs." + total);
                        } else {
                            System.out.println("Not enough seats available!");
                        }
                    } else {
                        System.out.println("Invalid flight selection!");
                    }
                    break;

                case 3:
                    System.out.print("Select Flight Number to cancel: ");
                    int cancelChoice = sc.nextInt() - 1;

                    if (cancelChoice >= 0 && cancelChoice < flightName.length) {
                        System.out.print("Enter number of tickets to cancel: ");
                        int cancelTickets = sc.nextInt();

                        availableSeats[cancelChoice] += cancelTickets;
                        System.out.println("Ticket cancelled successfully!");
                        System.out.println("Flight: " + flightName[cancelChoice]);
                        System.out.println("Tickets Cancelled: " + cancelTickets);
                    } else {
                        System.out.println("Invalid flight selection!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Airline Reservation System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
*************************OUTPUT***************************
===== AIRLINE TICKET RESERVATION SYSTEM =====
1. Show Flights
2. Book Ticket
3. Cancel Ticket
4. Exit
Enter your choice: 1

--- Available Flights ---
1. Air India | Mumbai -> Delhi | Price: Rs.4500 | Seats: 5
2. IndiGo | Pune -> Bangalore | Price: Rs.3500 | Seats: 4
3. SpiceJet | Delhi -> Goa | Price: Rs.4000 | Seats: 6

===== AIRLINE TICKET RESERVATION SYSTEM =====
1. Show Flights
2. Book Ticket
3. Cancel Ticket
4. Exit
Enter your choice: 2
Select Flight Number to book: 2
Enter number of tickets: 3
Ticket booked successfully!
Flight: IndiGo
Tickets: 3
Total Amount: Rs.10500
===== AIRLINE TICKET RESERVATION SYSTEM =====
1. Show Flights
2. Book Ticket
3. Cancel Ticket
4. Exit
Enter your choice: 3
Select Flight Number to cancel: 2
Enter number of tickets to cancel: 2
Ticket cancelled successfully!
Flight: IndiGo
Tickets Cancelled: 2

===== AIRLINE TICKET RESERVATION SYSTEM =====
1. Show Flights
2. Book Ticket
3. Cancel Ticket
4. Exit
Enter your choice: 4
Thank you for using Airline Reservation System!

========================================================================================================================
