import java.util.Scanner;


public class ReservationApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static Room[] rooms;

    public static void main(String[] args) {
        loadRooms();
        int choice = -1;

        while (choice != 0) {
            System.out.println();
            System.out.println("=== Room Reservation System ===");
            System.out.println("[1] View rooms  [2] Reserve room  [0] Exit");
            Integer input = readInt("Choose: ");

            if (input == null) {
                System.out.println("Please enter a number.");
                continue;
            }
            choice = input;

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    reserveRoom();
                    break;
                case 0:
                    System.out.println("Thank you. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1, 2 or 0.");
            }
        }
    }

    private static void loadRooms() {
        rooms = new Room[] {
            new StandardRoom(101, 2, 1200.00),
            new StandardRoom(102, 2, 1200.00),
            new StandardRoom(103, 3, 1500.00),
            new DeluxeRoom(201, 2, 2500.00),
            new DeluxeRoom(202, 4, 3200.00),
            new DeluxeRoom(203, 5, 4000.00)
        };
    }

    private static void viewRooms() {
        System.out.println();
        System.out.printf("%-6s %-10s %-9s %-14s %s%n",
                "Room", "Type", "Capacity", "Rate/night", "Status");
        for (Room r : rooms) {
            r.displayInfo();
        }
    }

    private static void reserveRoom() {
        Integer number = readInt("Enter room number: ");
        if (number == null) {
            System.out.println("Room number must be a number.");
            return;
        }
        Room room = findRoom(number);
        if (room == null) {
            System.out.println("Room " + number + " does not exist.");
            return;
        }
        if (room.isReserved()) {
            System.out.println("Room " + number + " is already reserved.");
            return;
        }

        System.out.print("Enter guest name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Guest name cannot be blank.");
            return;
        }

        Integer guests = readInt("Number of guests: ");
        if (guests == null) {
            System.out.println("Number of guests must be a number.");
            return;
        }
        if (guests < 1) {
            System.out.println("There must be at least 1 guest.");
            return;
        }
        if (guests > room.getCapacity()) {
            System.out.println("Room " + number + " only fits " + room.getCapacity() + " guest(s).");
            return;
        }

        Integer nights = readInt("Number of nights: ");
        if (nights == null) {
            System.out.println("Number of nights must be a number.");
            return;
        }
        if (nights < 1) {
            System.out.println("Nights must be at least 1.");
            return;
        }

        Reservable reservable = room;
        reservable.reserve(name);

        printSummary(room, guests, nights);
    }

    private static void printSummary(Room room, int guests, int nights) {
        double roomCharge = room.getRatePerNight() * nights;
        double extras = room.getExtras(nights);
        double total = room.computeCost(nights);

        System.out.println();
        System.out.println("---------- Reservation Summary ----------");
        System.out.println("Guest   : " + room.getGuestName() + " (" + guests + " guest/s)");
        System.out.println("Room    : " + room.getRoomNumber() + " (" + room.getType() + ")");
        System.out.println("Nights  : " + nights);
        System.out.printf("Rate    : PHP %,.2f/night%n", room.getRatePerNight());
        System.out.printf("Room chg: PHP %,.2f%n", roomCharge);
        System.out.printf("Extras  : PHP %,.2f (%s)%n", extras, room.getExtrasLabel());
        System.out.printf("TOTAL   : PHP %,.2f%n", total);
        System.out.println("Room " + room.getRoomNumber() + " is now Reserved.");
        System.out.println("-----------------------------------------");
    }

    private static Room findRoom(int number) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == number) {
                return r;
            }
        }
        return null;
    }

    private static Integer readInt(String prompt) {
        System.out.print(prompt);
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}