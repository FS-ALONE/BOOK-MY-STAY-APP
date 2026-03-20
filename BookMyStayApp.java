import java.io.*;
import java.util.*;

class Reservation implements Serializable {
    String reservationId;
    String guestName;
    String roomType;

    Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class RoomInventory implements Serializable {
    HashMap<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
    }

    void display() {
        System.out.println("Inventory:");
        for (String key : inventory.keySet()) {
            System.out.println(key + " -> " + inventory.get(key));
        }
    }
}

class BookingHistory implements Serializable {
    List<Reservation> history = new ArrayList<>();

    void add(Reservation r) {
        history.add(r);
    }

    void display() {
        System.out.println("\nBooking History:");
        for (Reservation r : history) {
            System.out.println(r.reservationId + " | " + r.guestName + " | " + r.roomType);
        }
    }
}

class PersistenceService {

    void save(RoomInventory inventory, BookingHistory history) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.ser"))) {
            oos.writeObject(inventory);
            oos.writeObject(history);
            System.out.println("\nState saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    Object[] load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.ser"))) {
            RoomInventory inventory = (RoomInventory) ois.readObject();
            BookingHistory history = (BookingHistory) ois.readObject();
            System.out.println("State loaded successfully.\n");
            return new Object[]{inventory, history};
        } catch (Exception e) {
            System.out.println("No previous data found. Starting fresh.\n");
            return null;
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        PersistenceService ps = new PersistenceService();

        RoomInventory inventory;
        BookingHistory history;

        Object[] data = ps.load();

        if (data != null) {
            inventory = (RoomInventory) data[0];
            history = (BookingHistory) data[1];
        } else {
            inventory = new RoomInventory();
            history = new BookingHistory();
        }

        System.out.println("Hotel Booking System v12.0\n");

        history.add(new Reservation("RES201", "Loki", "Single Room"));
        history.add(new Reservation("RES202", "Arjun", "Double Room"));

        inventory.display();
        history.display();

        ps.save(inventory, history);
    }
}