/**
 * HotelBookingApp
 *
 * <p>This class represents the entry point of the Hotel Booking Management System.
 * It demonstrates how a Java application begins execution using the main() method.
 * The program prints a welcome message along with the application name and version.</p>
 *
 * <p>This initial use case focuses on understanding the basic structure of a Java program,
 * including class declaration, the main method, console output, and execution flow.</p>
 *
 * @author Rithvik
 * @version 1.0
 */

public class HotelBookingApp {

    /**
     * Main method - Entry point of the application.
     * The JVM starts execution from this method.
     *
     * @param args command line arguments (not used in this program)
     */
    public static void main(String[] args) {

        // Application name and version
        String applicationName = "Hotel Booking Management System";
        String version = "Version 1.0";

        // Display welcome message
        System.out.println("========================================");
        System.out.println("Welcome to the " + applicationName);
        System.out.println(version);
        System.out.println("========================================");

        System.out.println("Application started successfully.");

        // Application ends
        System.out.println("Application terminated.");
    }
}