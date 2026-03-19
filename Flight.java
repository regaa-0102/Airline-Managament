import java.io.Serializable;

public class Flight implements Serializable {
    private String flightId;
    private String airlineName;
    private String source;
    private String destination;
    private String date;
    private String time;

    public Flight(String flightId, String airlineName,
                  String source, String destination,
                  String date, String time) {
        this.flightId = flightId;
        this.airlineName = airlineName;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.time = time;
    }

    public String getFlightId() {
        return flightId;
    }

    @Override
    public String toString() {
        return "--------------------------------------\n" +
                "Flight ID   : " + flightId + "\n" +
                "Airline     : " + airlineName + "\n" +
                "Route       : " + source + " → " + destination + "\n" +
                "Date        : " + date + "\n" +
                "Time        : " + time + "\n" +
                "--------------------------------------";
    }
}
