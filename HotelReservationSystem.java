import java.util.ArrayList;
import java.util.Scanner;

// Class representing a Hotel Room
class Room {
    int roomNumber;
    String category; // Standard, Deluxe, Suite
    double price;
    boolean isAvailable;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " [" + category + "] - $" + price + "/night";
    }
}

// Class representing a Booking
class Booking {
    int bookingId;
    String guestName;
    Room room;
    boolean isPaid;

    public Booking(int bookingId, String guestName, Room room, boolean isPaid) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.room = room;
        this.isPaid = isPaid;
    }

    public void showDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + room.roomNumber + " (" + room.category + ")");
        System.out.println("Status: " + (isPaid ? "Confirmed & Paid" : "Payment Pending"));
        System.out.println("-------------------------");
    }
}

// Main System Class
public class HotelReservationSystem {
    private static ArrayList<Room> rooms = new ArrayList<>();
    private static ArrayList<Booking> bookings = new ArrayList<>();
    private static int bookingCounter = 1001; // Auto-increment booking IDs

    public static void main(String[] args) {
        initializeRooms();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. Search Available Rooms");
            System.out.println("2. Make Reservation");
            System.out.println("3. View Booking Details");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayAvailableRooms();
                    break;
                case 2:
                    makeReservation(scanner);
                    break;
                case 3:
                    viewBooking(scanner);
                    break;
                case 4:
                    cancelReservation(scanner);
                    break;
                case 5:
                    System.out.println("Thank you for using our system.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Initialize some dummy rooms
    private static void initializeRooms() {
        rooms.add(new Room(101, "Standard", 100.00));
        rooms.add(new Room(102, "Standard", 100.00));
        rooms.add(new Room(201, "Deluxe", 200.00));
        rooms.add(new Room(202, "Deluxe", 200.00));
        rooms.add(new Room(301, "Suite", 500.00));
    }

    private static void displayAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;
        for (Room r : rooms) {
            if (r.isAvailable) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No rooms available.");
    }

    private static void makeReservation(Scanner scanner) {
        displayAvailableRooms();
        System.out.print("\nEnter Room Number to book: ");
        int roomNum = scanner.nextInt();
        
        Room selectedRoom = null;
        for (Room r : rooms) {
            if (r.roomNumber == roomNum && r.isAvailable) {
                selectedRoom = r;
                break;
            }
        }

        if (selectedRoom != null) {
            System.out.print("Enter Guest Name: ");
            scanner.nextLine(); // consume newline
            String name = scanner.nextLine();

            // Payment Simulation
            System.out.println("Total Price: $" + selectedRoom.price);
            System.out.print("Confirm Payment? (yes/no): ");
            String payment = scanner.next();

            if (payment.equalsIgnoreCase("yes")) {
                selectedRoom.isAvailable = false;
                Booking newBooking = new Booking(bookingCounter++, name, selectedRoom, true);
                bookings.add(newBooking);
                System.out.println("Booking Successful! Your Booking ID is: " + newBooking.bookingId);
            } else {
                System.out.println("Booking Cancelled (Payment not received).");
            }
        } else {
            System.out.println("Invalid Room Number or Room not available.");
        }
    }

    private static void viewBooking(Scanner scanner) {
        System.out.print("Enter Booking ID: ");
        int id = scanner.nextInt();
        boolean found = false;

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                b.showDetails();
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Booking not found.");
    }

    private static void cancelReservation(Scanner scanner) {
        System.out.print("Enter Booking ID to cancel: ");
        int id = scanner.nextInt();
        Booking toCancel = null;

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                toCancel = b;
                break;
            }
        }

        if (toCancel != null) {
            toCancel.room.isAvailable = true; // Free up the room
            bookings.remove(toCancel);
            System.out.println("Booking " + id + " has been cancelled. Refund initiated.");
        } else {
            System.out.println("Booking ID not found.");
        }
    }
}