
class BusReservation {
    int seats = 1;

    synchronized void bookSeat(String name) {
        System.out.println(name + " is trying to book a seat.");

        if (seats > 0) {
            System.out.println("Seat available for " + name);
            seats--;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println("Sorry " + name + ", seat is not available.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;

    Customer(BusReservation bus, String name) {
        super(name);
        this.bus = bus;
    }

    public void run() {
        bus.bookSeat(getName());
    }
}

public class bus_reservation {
    public static void main(String[] args) {
        BusReservation bus = new BusReservation();

        Customer c1 = new Customer(bus, "Customer 1");
        Customer c2 = new Customer(bus, "Customer 2");
        Customer c3 = new Customer(bus, "Customer 3");

        c1.start();
        c2.start();
        c3.start();
        System.out.println("MOHAMMED_NABEEL_1WN25CS138");
    }
}
