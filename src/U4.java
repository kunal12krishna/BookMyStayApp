import java.util.HashMap;

/**
 * =============================================================
 * ABSTRACT CLASS - Room
 * =============================================================
 * Represents common properties of hotel rooms
 * @version 4.1
 */

abstract class Room {

    protected int numberOfBeds;
    protected int squareFeet;
    protected double pricePerNight;

    public Room(int numberOfBeds, int squareFeet, double pricePerNight) {
        this.numberOfBeds = numberOfBeds;
        this.squareFeet = squareFeet;
        this.pricePerNight = pricePerNight;
    }

    public void displayRoomDetails() {
        System.out.println("Beds: " + numberOfBeds);
        System.out.println("Size: " + squareFeet + " sqft");
        System.out.println("Price per night: " + pricePerNight);
    }
}

/**
 * =============================================================
 * CLASS - SingleRoom
 * =============================================================
 */

class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 250, 1500.0);
    }
}

/**
 * =============================================================
 * CLASS - DoubleRoom
 * =============================================================
 */

class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 400, 2500.0);
    }
}

/**
 * =============================================================
 * CLASS - SuiteRoom
 * =============================================================
 */

class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 750, 5000.0);
    }
}

/**
 * =============================================================
 * CLASS - RoomInventory
 * =============================================================
 * Holds centralized inventory data
 */

class RoomInventory {

    private HashMap<String, Integer> inventory;

    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 0);   // Example unavailable room
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }
}

/**
 * =============================================================
 * CLASS - RoomSearchService
 * =============================================================
 * Provides read-only access to available rooms
 */

class RoomSearchService {

    private RoomInventory inventory;

    public RoomSearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }

    public void displayAvailableRooms(Room[] rooms) {

        System.out.println("Available Rooms\n");

        for (Room room : rooms) {

            String roomType = room.getClass().getSimpleName().replace("Room", " Room");

            int availability = inventory.getAvailability(roomType);

            if (availability > 0) {

                System.out.println(roomType + ":");
                room.displayRoomDetails();
                System.out.println("Available: " + availability);
                System.out.println();
            }
        }
    }
}

/**
 * =============================================================
 * MAIN CLASS - UseCase4RoomSearch
 * =============================================================
 * Demonstrates searching available rooms without modifying state
 * @version 4.1
 */

public class U4 {

    public static void main(String[] args) {

        System.out.println("Room Search & Availability Check\n");

        RoomInventory inventory = new RoomInventory();

        Room[] rooms = {
                new SingleRoom(),
                new DoubleRoom(),
                new SuiteRoom()
        };

        RoomSearchService searchService = new RoomSearchService(inventory);

        searchService.displayAvailableRooms(rooms);
    }
}