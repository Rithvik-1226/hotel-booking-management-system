/**
 * Entry point of the Hotel Booking Management System.
 */
public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("Hotel Booking Management System");
        System.out.println("Version 1.0");
        System.out.println("=================================\n");

        // Create room objects (polymorphism)
        Room singleRoom = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suiteRoom = new SuiteRoom();

        // Static availability variables
        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        System.out.println("Room Information\n");

        singleRoom.displayRoomDetails();
        System.out.println("Available: " + singleAvailable);
        System.out.println("------------------------------");

        doubleRoom.displayRoomDetails();
        System.out.println("Available: " + doubleAvailable);
        System.out.println("------------------------------");

        suiteRoom.displayRoomDetails();
        System.out.println("Available: " + suiteAvailable);
        System.out.println("------------------------------");
    }
}