package exercise_2;

// --- CancelCommand.java (Concrete Command) ---
public class CancelCommand implements Command {
    private Room room;

    public CancelCommand(Room room) {
        this.room = room;
    }

    @Override
    public void execute() {
        if (!room.isBooked()) {
            Logger.log("ERROR", "Room " + room.getRoomNumber() + " is not booked, cannot cancel.");
        } else {
            room.cancelBooking();
            room.removeAllOccupants(); // Also clear occupants on cancellation
            Logger.log("SUCCESS", "Booking for Room " + room.getRoomNumber() + " cancelled.");
        }
    }
}