package exercise_2;

// --- Room.java ---
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private final int roomNumber;
    private final List<DeviceObserver> observers = new ArrayList<>();
    
    private int occupancyCount = 0;
    private boolean isOccupied = false;
    private boolean isBooked = false;
    private LocalDateTime bookingTime;
    private int bookingCount = 0; // For statistics

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        // Each room has its own AC and Light system observing it
        this.addObserver(new ACSystem(roomNumber));
        this.addObserver(new LightSystem(roomNumber));
    }

    // --- Observer Pattern Methods ---
    public void addObserver(DeviceObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (DeviceObserver observer : observers) {
            observer.update(this);
        }
    }

    // --- Business Logic ---
    public void addOccupants(int count) {
        this.occupancyCount += count;
        Logger.log("INFO", "Room " + roomNumber + " now has " + occupancyCount + " occupant(s).");
        updateOccupancyState();
    }
    
    public void removeAllOccupants() {
        this.occupancyCount = 0;
        Logger.log("INFO", "All occupants have left Room " + roomNumber + ".");
        updateOccupancyState();
    }

    private void updateOccupancyState() {
        boolean previouslyOccupied = this.isOccupied;
        // A room is considered "occupied" if 2 or more people are in it [cite: 88]
        this.isOccupied = this.occupancyCount >= 2;
        
        if (previouslyOccupied != this.isOccupied) {
            Logger.log("STATE CHANGE", "Room " + roomNumber + " occupancy state changed to: " + (isOccupied ? "Occupied" : "Unoccupied"));
            notifyObservers();
        }
    }
    
    public void book(LocalDateTime time) {
        this.isBooked = true;
        this.bookingTime = time;
        this.bookingCount++; // For stats
    }
    
    public void cancelBooking() {
        this.isBooked = false;
        this.bookingTime = null;
    }
    
    // Simulates checking if the room is occupied within 5 minutes of booking [cite: 89]
    public boolean isBookingExpired() {
        if (isBooked && !isOccupied) {
            long minutesSinceBooking = ChronoUnit.MINUTES.between(bookingTime, LocalDateTime.now());
            return minutesSinceBooking > 5;
        }
        return false;
    }

    // --- Getters for state ---
    public int getRoomNumber() { return roomNumber; }
    public boolean isOccupied() { return isOccupied; }
    public boolean isBooked() { return isBooked; }
    public int getBookingCount() { return bookingCount; }
    @Override
    public String toString() {
        return "Room " + roomNumber + " [Booked: " + isBooked + ", Occupied: " + isOccupied + ", Occupants: " + occupancyCount + "]";
    }
}