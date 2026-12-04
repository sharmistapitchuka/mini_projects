
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelService hotel = new HotelService();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" HOTEL BOOKING MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    hotel.showRooms();
                    break;

                case 2:
                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Number of Nights: ");
                    int nights = sc.nextInt();

                    hotel.bookRoom(roomNumber, name, nights);
                    break;

                case 3:
                    hotel.showBookings();
                    break;

                case 4:
                    System.out.print("Enter Booking ID: ");
                    int bookingId = sc.nextInt();
                    hotel.cancelBooking(bookingId);
                    break;

                case 5:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
