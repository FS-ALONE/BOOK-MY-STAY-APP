import java.util.*;

class AddOnService {
    String name;
    double price;

    AddOnService(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class AddOnServiceManager {

    private HashMap<String, List<AddOnService>> serviceMap = new HashMap<>();

    void addService(String reservationId, AddOnService service) {
        serviceMap
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);
    }

    void displayServices(String reservationId) {
        List<AddOnService> services = serviceMap.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No add-on services for Reservation ID: " + reservationId);
            return;
        }

        System.out.println("Services for Reservation ID: " + reservationId);
        for (AddOnService s : services) {
            System.out.println(s.name + " - " + s.price);
        }
    }

    double calculateTotalCost(String reservationId) {
        List<AddOnService> services = serviceMap.get(reservationId);

        double total = 0;
        if (services != null) {
            for (AddOnService s : services) {
                total += s.price;
            }
        }
        return total;
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        String reservation1 = "RES101";
        String reservation2 = "RES102";

        manager.addService(reservation1, new AddOnService("Breakfast", 500));
        manager.addService(reservation1, new AddOnService("Airport Pickup", 800));

        manager.addService(reservation2, new AddOnService("Extra Bed", 700));

        System.out.println("Hotel Booking System v7.0\n");

        manager.displayServices(reservation1);
        System.out.println("Total Add-On Cost: " + manager.calculateTotalCost(reservation1) + "\n");

        manager.displayServices(reservation2);
        System.out.println("Total Add-On Cost: " + manager.calculateTotalCost(reservation2));
    }
}