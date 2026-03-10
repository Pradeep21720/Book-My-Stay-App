import java.util.HashMap;
import java.util.Map;

class Room {

    String roomType;
    int beds;
    double price;

    Room(String roomType, int beds, double price) {
        this.roomType = roomType;
        this.beds = beds;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Beds: " + beds);
        System.out.println("Price per night: $" + price);
    }
}

class RoomInventory {

    private HashMap<String, Integer> inventory;

    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 0);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public Map<String, Integer> getAllAvailability() {
        return inventory;
    }
}

public class UseCase4RoomSearch {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Hotel Booking System");
        System.out.println("Version 4.0");
        System.out.println("=================================");

        RoomInventory inventory = new RoomInventory();

        Map<String, Room> rooms = new HashMap<>();

        rooms.put("Single Room", new Room("Single Room", 1, 100));
        rooms.put("Double Room", new Room("Double Room", 2, 180));
        rooms.put("Suite Room", new Room("Suite Room", 3, 350));

        System.out.println("\nAvailable Rooms:\n");

        for (String type : inventory.getAllAvailability().keySet()) {

            int available = inventory.getAvailability(type);

            if (available > 0) {

                Room room = rooms.get(type);

                room.displayDetails();
                System.out.println("Available: " + available);
                System.out.println("----------------------");
            }
        }

        System.out.println("Search completed. Inventory unchanged.");
    }
}