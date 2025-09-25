// Abstract class
abstract class Ticket {
    protected String passengerName;
    protected int distance;  // in kilometers

    // Constructor
    public Ticket(String passengerName, int distance) {
        this.passengerName = passengerName;
        this.distance = distance;
    }

    // Abstract method
    public abstract double getPrice();

    // Common method
    public void displayTicketInfo() {
        System.out.println("Passenger: " + passengerName);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Ticket Price: " + getPrice());
        System.out.println("----------------------");
    }
}

// Concrete class: BusTicket
class BusTicket extends Ticket {
    private double ratePerKm = 1.5;  // Example rate

    public BusTicket(String passengerName, int distance) {
        super(passengerName, distance);
    }

    @Override
    public double getPrice() {
        return distance * ratePerKm;
    }
}

// Concrete class: TrainTicket
class TrainTicket extends Ticket {
    private double ratePerKm = 1.0; 
    private double reservationCharge = 50; 

    public TrainTicket(String passengerName, int distance) {
        super(passengerName, distance);
    }

    @Override
    public double getPrice() {
        return (distance * ratePerKm) + reservationCharge;
    }
}

// Main class
public class TicketSystem {
    public static void main(String[] args) {
        Ticket busTicket = new BusTicket("Alice", 100);
        Ticket trainTicket = new TrainTicket("Bob", 100);

        busTicket.displayTicketInfo();
        trainTicket.displayTicketInfo();
    }
}
