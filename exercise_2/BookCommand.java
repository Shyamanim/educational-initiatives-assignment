package exercise_2;

// --- BookCommand.java (Concrete Command) ---
import java.time.LocalDateTime;

public class BookCommand implements Command {
    private Room room;

    public BookCommand(Room room) {
        this.room = room;
    }

    @Override
    public void execute() {
        if (room.isBooked()) {
            Logger.log("ERROR", "Room " + room.getRoomNumber() + " is already booked.");
        } else {
            room.book(LocalDateTime.now()); // Book for the current time
            Logger.log("SUCCESS", "Room " + room.getRoomNumber() + " booked successfully.");
        }
    }
}
