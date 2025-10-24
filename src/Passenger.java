public class Passenger extends Person implements Comparable<Passenger> {
    private final String passportNumber;
    private final int loyaltyPoints;

    public Passenger(int id, String name, String passportNumber, int loyaltyPoints) {
        super(id, name);
        this.passportNumber = passportNumber;
        this.loyaltyPoints = loyaltyPoints;
    }

    @Override
    public int compareTo(Passenger other) {
        // loyaltyPoints бойынша кері ретпен сұрыптау
        return Integer.compare(other.loyaltyPoints, this.loyaltyPoints);
    }

    @Override
    public String toString() {
        return getName() + " | Паспорт: " + passportNumber +
                " | Ұпай: " + loyaltyPoints;
    }
}