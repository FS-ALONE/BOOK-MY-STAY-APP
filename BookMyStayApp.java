import java.util.*;

class Reservation {
    String reservationId;
    String guestName;
    String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    void display() {
        System.out.println("Reservation ID: " + reservationId +
                " | Guest: " + guestName +
                " | Room Type: " + roomType);
    }
}

class BookingHistory {

    private List<Reservation> history = new ArrayList<>();

    void addReservation(Reservation r) {
        history.add(r);
    }

    List<Reservation> getAllReservations() {
        return history;
    }
}

class BookingReportService {

    void displayAllBookings(List<Reservation> reservations) {
        System.out.println("Booking History:\n");
        for (Reservation r : reservations) {
            r.display();
        }
    }

    void generateSummary(List<Reservation> reservations) {
        HashMap<String, Integer> summary = new HashMap<>();

        for (Reservation r : reservations) {
            summary.put(r.roomType, summary.getOrDefault(r.roomType, 0) + 1);
        }

        System.out.println("\nBooking Summary:\n");
        for (String type : summary.keySet()) {
            System.out.println(type + " -> " + summary.get(type));
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("RES101", "Loki", "Single Room"));
        history.addReservation(new Reservation("RES102", "Arjun", "Double Room"));
        history.addReservation(new Reservation("RES103", "Meena", "Suite Room"));
        history.addReservation(new Reservation("RES104", "Rahul", "Single Room"));

        BookingReportService reportService = new BookingReportService();

        System.out.println("Hotel Booking System v8.0\n");

        reportService.displayAllBookings(history.getAllReservations());

        reportService.generateSummary(history.getAllReservations());
    }
}