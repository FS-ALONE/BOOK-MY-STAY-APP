import java.util.*;

class InvalidBookingException extends Exception {
    InvalidBookingException(String message) {
        super(message);
    }
}

class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

class RoomInventory {

    private HashMap<String, Integer> inventory = new HashMap<>();

    RoomInventory() {
        inventory.put("Single Room", 1);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0);
    }

    boolean isValidRoomType(String type) {
        return inventory.containsKey(type);
    }

    int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    void reduceAvailability(String type) throws InvalidBookingException {
        int current = getAvailability(type);

        if (current <= 0) {
            throw new InvalidBookingException("No availability for room type: " + type);
        }

        inventory.put(type, current - 1);
    }
}

class BookingValidator {

    static void validate(Reservation r, RoomInventory inventory) throws InvalidBookingException {

        if (r.guestName == null || r.guestName.trim().isEmpty()) {
            throw new InvalidBookingException("Guest name cannot be empty");
        }

        if (!inventory.isValidRoomType(r.roomType)) {
            throw new InvalidBookingException("Invalid room type: " + r.roomType);
        }

        if (inventory.getAvailability(r.roomType) <= 0) {
            throw new InvalidBookingException("Room not available: " + r.roomType);
        }
    }
}

class BookingService {

    private RoomInventory inventory;

    BookingService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    void book(Reservation r) {
        try {
            BookingValidator.validate(r, inventory);

            inventory.reduceAvailability(r.roomType);

            System.out.println("Booking Successful: " + r.guestName +
                    " | " + r.roomType);

        } catch (InvalidBookingException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService(inventory);

        System.out.println("Hotel Booking System v9.0\n");

        service.book(new Reservation("Loki", "Single Room"));     
        service.book(new Reservation("", "Double Room"));          
        service.book(new Reservation("Arjun", "Luxury Room"));     
        service.book(new Reservation("Meena", "Suite Room"));      
        service.book(new Reservation("Rahul", "Single Room"));     
    }
}