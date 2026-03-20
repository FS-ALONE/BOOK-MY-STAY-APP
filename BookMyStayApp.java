import java.util.*;

class Reservation {
    String reservationId;
    String guestName;
    String roomType;
    String roomId;

    Reservation(String reservationId, String guestName, String roomType, String roomId) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }
}

class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    void increaseAvailability(String type) {
        inventory.put(type, inventory.getOrDefault(type, 0) + 1);
    }

    void display() {
        System.out.println("Inventory State:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " -> " + inventory.get(type));
        }
    }
}

class BookingHistory {

    private HashMap<String, Reservation> history = new HashMap<>();

    void add(Reservation r) {
        history.put(r.reservationId, r);
    }

    Reservation get(String id) {
        return history.get(id);
    }

    void remove(String id) {
        history.remove(id);
    }
}

class CancellationService {

    private RoomInventory inventory;
    private BookingHistory history;
    private Stack<String> rollbackStack = new Stack<>();

    CancellationService(RoomInventory inventory, BookingHistory history) {
        this.inventory = inventory;
        this.history = history;
    }

    void cancel(String reservationId) {

        Reservation r = history.get(reservationId);

        if (r == null) {
            System.out.println("Cancellation Failed: Invalid Reservation ID");
            return;
        }

        rollbackStack.push(r.roomId);

        inventory.increaseAvailability(r.roomType);

        history.remove(reservationId);

        System.out.println("Cancellation Successful: " + reservationId +
                " | Room Released: " + r.roomId);
    }

    void showRollbackStack() {
        System.out.println("\nRollback Stack:");
        for (String id : rollbackStack) {
            System.out.println(id);
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();

        history.add(new Reservation("RES101", "Loki", "Single Room", "SI101"));
        history.add(new Reservation("RES102", "Arjun", "Double Room", "DO201"));

        CancellationService service = new CancellationService(inventory, history);

        System.out.println("Hotel Booking System v10.0\n");

        service.cancel("RES101");
        service.cancel("RES999");

        service.showRollbackStack();

        System.out.println();
        inventory.display();
    }
}