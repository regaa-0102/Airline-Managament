import java.io.Serializable;

public class Booking implements Serializable {
    private String passengerName;
    private String flightId;

    public Booking(String passengerName, String flightId) {
        this.passengerName = passengerName;
        this.flightId = flightId;
    }

    @Override
    public String toString() {
        return "Passenger Name : " + passengerName +
                "\nFlight ID      : " + flightId +
                "\n--------------------------------------";
    }
}
