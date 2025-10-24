public class Main {
    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();

        Flight f1 = new Flight("KC101", "Алматы", "Астана", 3);
        system.addFlight(f1);

        Passenger p1 = new Passenger(1, "Айгерім", "A123456", 150);
        Passenger p2 = new Passenger(2, "Ержан", "B789012", 300);
        Passenger p3 = new Passenger(3, "Мадина", "C345678", 220);

        system.bookTicket(p1, "KC101");
        system.bookTicket(p2, "KC101");
        system.bookTicket(p3, "KC101");

        System.out.println("\n📋 Рейстегі жолаушылар:");
        for (Passenger p : system.getPassengers("KC101")) {
            System.out.println(p);
        }

        System.out.println("\n⭐ Ең үздік жолаушылар:");
        for (Passenger p : system.getTopPassengers(2)) {
            System.out.println(p);
        }
    }
}