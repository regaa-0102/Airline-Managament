import java.util.ArrayList;
import java.util.Scanner;

public class AirlineManagementSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== AIRLINE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Flight");
            System.out.println("2. View Flights");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addFlight();
                    break;
                case 2:
                    viewFlights();
                    break;
                case 3:
                    bookTicket();
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addFlight() {

        System.out.print("Enter Flight ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Airline Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String dest = sc.nextLine();

        System.out.print("Enter Date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        System.out.print("Enter Time (HH:MM): ");
        String time = sc.nextLine();

        Flight flight = new Flight(id, name, source, dest, date, time);

        ArrayList<Flight> flights = FileService.loadFlights();
        flights.add(flight);
        FileService.saveFlights(flights);

        System.out.println("Flight added successfully!");
    }

    static void viewFlights() {
        ArrayList<Flight> flights = FileService.loadFlights();

        if (flights.isEmpty()) {
            System.out.println("No flights available.");
            return;
        }

        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    static void bookTicket() {

        ArrayList<Flight> flights = FileService.loadFlights();

        if (flights.isEmpty()) {
            System.out.println("No flights available to book.");
            return;
        }

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Flight ID: ");
        String flightId = sc.nextLine();

        boolean found = false;
        for (Flight f : flights) {
            if (f.getFlightId().equals(flightId)) {
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Flight not found!");
            return;
        }

        Booking booking = new Booking(name, flightId);

        ArrayList<Booking> bookings = FileService.loadBookings();
        bookings.add(booking);
        FileService.saveBookings(bookings);

        System.out.println("Ticket booked successfully!");
    }

    static void viewBookings() {

        ArrayList<Booking> bookings = FileService.loadBookings();

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {
            System.out.println(b);
        }
    }
}
