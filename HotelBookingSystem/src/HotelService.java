
import java.util.ArrayList;

public class HotelService {
    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 101;

    public HotelService() {
        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Single", 1000));
        rooms.add(new Room(201, "Double", 1800));
        rooms.add(new Room(202, "Double", 1800));
        rooms.add(new Room(301, "Deluxe", 3000));
        rooms.add(new Room(302, "Deluxe", 3000));
    }

    public void showRooms() {
        System.out.println("\n--- ROOM DETAILS ---");
        for (Room room : rooms) {
            room.display();
        }
    }

    public void bookRoom(int roomNumber, String customerName, int nights) {
        if (customerName.trim().isEmpty() || nights <= 0) {
            System.out.println("Enter valid customer details and nights.");
            return;
        }

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && room.isAvailable()) {
                Booking booking = new Booking(
                        nextBookingId++, customerName, room, nights);

                bookings.add(booking);
                room.setAvailable(false);

                System.out.println("Room booked successfully!");
                booking.display();
                return;
            }
        }

        System.out.println("Room not available or invalid room number.");
    }

    public void showBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            booking.display();
        }
    }

    public void cancelBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                booking.getRoom().setAvailable(true);
                bookings.remove(booking);
                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }
}
