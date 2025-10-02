package exercise_2;

// --- OfficeManager.java (Singleton) ---
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OfficeManager {
    private static OfficeManager instance;
    private final List<Room> rooms;

    // Private constructor to prevent direct instantiation
    private OfficeManager(int roomCount) {
        rooms = new ArrayList<>();
        for (int i = 1; i <= roomCount; i++) {
            rooms.add(new Room(i));
        }
        Logger.log("SYSTEM", "Office configured with " + roomCount + " meeting rooms.");
    }

    // The single point of access to the instance [cite: 97]
    public static OfficeManager getInstance(int roomCount) {
        if (instance == null) {
            instance = new OfficeManager(roomCount);
        }
        return instance;
    }

    public Room getRoom(int roomNumber) {
        if (roomNumber > 0 && roomNumber <= rooms.size()) {
            return rooms.get(roomNumber - 1);
        }
        return null;
    }

    public void displayAllRoomStatuses() {
        System.out.println("\n--- Office Status ---");
        for (Room room : rooms) {
            System.out.println(room);
        }
        System.out.println("---------------------\n");
    }
    
    // Optional requirement: Room usage statistics [cite: 92]
    public void displayUsageStatistics() {
        System.out.println("\n--- Room Usage Statistics ---");
        for (Room room : rooms) {
            System.out.println("Room " + room.getRoomNumber() + " has been booked " + room.getBookingCount() + " times.");
        }
        System.out.println("---------------------------\n");
    }
}