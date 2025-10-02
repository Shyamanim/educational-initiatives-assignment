package exercise_2;

// --- CheckStatusCommand.java (Concrete Command) ---
public class CheckStatusCommand implements Command {
    private Room room;
    
    public CheckStatusCommand(Room room) {
        this.room = room;
    }
    
    @Override
    public void execute() {
        if (room.isBookingExpired()) {
            Logger.log("SYSTEM", "Room " + room.getRoomNumber() + " was not occupied within 5 minutes.");
            room.cancelBooking();
            // Optional requirement: Notify user [cite: 94]
            Logger.log("NOTIFICATION", "User notified that booking for Room " + room.getRoomNumber() + " was auto-released.");
        } else if (room.isBooked() && !room.isOccupied()) {
            Logger.log("INFO", "Room " + room.getRoomNumber() + " is booked but not yet occupied.");
        } else {
            Logger.log("INFO", "Room " + room.getRoomNumber() + " status is normal.");
        }
    }
}