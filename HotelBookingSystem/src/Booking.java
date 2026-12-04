
import java.time.LocalDate;

public class Booking {
    private int bookingId;
    private String customerName;
    private Room room;
    private int nights;
    private double totalAmount;
    private LocalDate bookingDate;

    public Booking(int bookingId, String customerName,
                   Room room, int nights) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
        this.nights = nights;
        this.totalAmount = room.getPrice() * nights;
        this.bookingDate = LocalDate.now();
    }

    public int getBookingId() {
        return bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public void display() {
        System.out.println("\n--------- BOOKING RECEIPT ---------");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Number of Nights: " + nights);
        System.out.println("Price per Night: Rs. " + room.getPrice());
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Booking Date: " + bookingDate);
        System.out.println("-----------------------------------");
    }
}
