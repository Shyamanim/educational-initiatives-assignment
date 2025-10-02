package exercise_2;

//Smart Office Facility

// --- Main.java ---
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Logger.log("SYSTEM", "Welcome to the Smart Office Facility Manager.");
        
        System.out.print("Enter the number of meeting rooms to configure: ");
        int roomCount = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        // Initialize the Singleton OfficeManager [cite: 86]
        OfficeManager office = OfficeManager.getInstance(roomCount);
        
        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine();
            String[] parts = input.split(" ");
            String action = parts[0].toLowerCase();
            Command command = null;

            try {
                int roomNumber = parts.length > 1 ? Integer.parseInt(parts[1]) : 0;
                Room room = (roomNumber > 0) ? office.getRoom(roomNumber) : null;
                
                if (room == null && roomNumber != 0 && !action.equals("stats") && !action.equals("statusall") && !action.equals("exit")) {
                    Logger.log("ERROR", "Invalid room number: " + roomNumber);
                    continue;
                }

                switch (action) {
                    case "book": // [cite: 87]
                        command = new BookCommand(room);
                        break;
                    case "cancel": // [cite: 87]
                        command = new CancelCommand(room);
                        break;
                    case "checkin":
                        int occupants = Integer.parseInt(parts[2]);
                        command = new AddOccupantCommand(room, occupants);
                        break;
                    case "checkstatus":
                        command = new CheckStatusCommand(room);
                        break;
                    case "statusall":
                        office.displayAllRoomStatuses();
                        break;
                    case "stats":
                        office.displayUsageStatistics();
                        break;
                    case "exit":
                        running = false;
                        Logger.log("SYSTEM", "Thank you for using the Smart Office Manager. Goodbye.");
                        break;
                    default:
                        Logger.log("ERROR", "Invalid command. Please try again.");
                        break;
                }
                
                if (command != null) {
                    command.execute();
                }

            } catch (Exception e) {
                Logger.log("EXCEPTION", "Invalid input or error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\nAvailable Commands:");
        System.out.println("  - book <roomNumber>");
        System.out.println("  - cancel <roomNumber>");
        System.out.println("  - checkin <roomNumber> <numOccupants>");
        System.out.println("  - checkstatus <roomNumber> (Simulates checking if booking expired)");
        System.out.println("  - statusall");
        System.out.println("  - stats");
        System.out.println("  - exit");
        System.out.print("Enter command: ");
    }
}