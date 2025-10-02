package exercise_2;

// --- LightSystem.java (Concrete Observer) ---
public class LightSystem implements DeviceObserver {
    private int roomNumber;

    public LightSystem(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public void update(Room room) {
        // Lights turn off if the room is not occupied [cite: 90]
        if (room.isOccupied()) {
            Logger.log("DEVICE", "Lights turned ON for Room " + roomNumber);
        } else {
            Logger.log("DEVICE", "Lights turned OFF for Room " + roomNumber);
        }
    }
}

