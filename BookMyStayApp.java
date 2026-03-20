import java.util.LinkedList;
import java.util.Queue;

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    void display() {
        System.out.println("Guest: " + guestName + ", Room Type: " + roomType);
    }
}

class BookingRequestQueue {

    private Queue<Reservation> queue;

    BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    void addRequest(Reservation reservation) {
        queue.add(reservation);
        System.out.println("Request added: " + reservation.guestName);
    }

    void displayQueue() {
        System.out.println("\nCurrent Booking Queue:\n");
        for (Reservation r : queue) {
            r.display();
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        System.out.println("Hotel Booking System v5.0\n");

        bookingQueue.addRequest(new Reservation("Loki", "Single Room"));
        bookingQueue.addRequest(new Reservation("Arjun", "Double Room"));
        bookingQueue.addRequest(new Reservation("Meena", "Suite Room"));

        bookingQueue.displayQueue();
    }
}