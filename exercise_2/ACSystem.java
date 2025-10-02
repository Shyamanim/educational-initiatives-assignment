package exercise_2;

// --- ACSystem.java (Concrete Observer) ---
public class ACSystem implements DeviceObserver {
    private int roomNumber;

    public ACSystem(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    @Override
    public void update(Room room) {
        // AC turns off if the room is not occupied [cite: 90]
        if (room.isOccupied()) {
            Logger.log("DEVICE", "AC turned ON for Room " + roomNumber);
        } else {
            Logger.log("DEVICE", "AC turned OFF for Room " + roomNumber);
        }
    }
}