import java.util.ArrayList;
import java.util.List;

public class Flight {
    private final String flightNumber;
    private final String departure;
    private final String destination;
    private final int capacity;
    private final List<Passenger> passengers;

    public Flight(String flightNumber, String departure, String destination, int capacity) {
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.capacity = capacity;
        this.passengers = new ArrayList<>();
    }

    public String getFlightNumber() { return flightNumber; }

    public List<Passenger> getPassengers() { return passengers; }

    public boolean addPassenger(Passenger p) {
        if (passengers.size() < capacity) {
            passengers.add(p);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Рейс " + flightNumber + " (" + departure + " → " + destination + ")";
    }
}