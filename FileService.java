import java.io.*;
import java.util.ArrayList;

public class FileService {

    private static final String FLIGHT_FILE = "flights.dat";
    private static final String BOOKING_FILE = "bookings.dat";

    public static void saveFlights(ArrayList<Flight> flights) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FLIGHT_FILE))) {
            oos.writeObject(flights);
        } catch (Exception e) {
            System.out.println("Error saving flights!");
        }
    }

    public static ArrayList<Flight> loadFlights() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FLIGHT_FILE))) {
            return (ArrayList<Flight>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static void saveBookings(ArrayList<Booking> bookings) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(BOOKING_FILE))) {
            oos.writeObject(bookings);
        } catch (Exception e) {
            System.out.println("Error saving bookings!");
        }
    }

    public static ArrayList<Booking> loadBookings() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(BOOKING_FILE))) {
            return (ArrayList<Booking>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
