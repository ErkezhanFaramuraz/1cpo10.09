import java.util.*;

public class BookingSystem {
    private final Map<String, Flight> flights;

    public BookingSystem() {
        flights = new HashMap<>();
    }

    public void addFlight(Flight flight) {
        flights.put(flight.getFlightNumber(), flight);
    }

    public void bookTicket(Passenger p, String flightNumber) {
        Flight flight = flights.get(flightNumber);
        if (flight == null) {
            System.out.println("Мұндай рейс табылмады!");
            return;
        }

        if (flight.addPassenger(p)) {
            System.out.println(p.getName() + " рейске тіркелді: " + flightNumber);
        } else {
            System.out.println("Рейс " + flightNumber + " толып кетті!");
        }
    }

    public List<Passenger> getPassengers(String flightNumber) {
        Flight flight = flights.get(flightNumber);
        if (flight == null) {
            System.out.println("Мұндай рейс табылмады!");
            return new ArrayList<>();
        }
        return flight.getPassengers();
    }

    public Set<Passenger> getTopPassengers(int n) {
        TreeSet<Passenger> sorted = new TreeSet<>();
        for (Flight f : flights.values()) {
            sorted.addAll(f.getPassengers());
        }

        Set<Passenger> top = new TreeSet<>();
        int count = 0;
        for (Passenger p : sorted) {
            if (count++ >= n) break;
            top.add(p);
        }
        return top;
    }
}