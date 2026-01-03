package hotelmanagrment;

import hotelmanagrment.service.HotelService;
import hotelmanagrment.util.InputUtil;

public class Main {
    public static void main(String[] args) {
        HotelService service = new HotelService();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Hotel Reservation System ===");
            System.out.println("1. Show All Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Reservations");
            System.out.println("5. Check Availability");
            System.out.println("6. Exit");

            int choice = InputUtil.getInt("Choose an option: ");

            switch (choice) {
                case 1 -> service.showRooms();
                case 2 -> {
                    int roomNumber = InputUtil.getInt("Enter Room Number: ");
                    String guestName = InputUtil.getString("Enter Guest Name: ");
                    boolean booked = service.bookRoom(roomNumber, guestName);
                    System.out.println(booked ? "✅ Room booked successfully!" : "⚠ Room not available!");
                }
                case 3 -> {
                    int roomNumber = InputUtil.getInt("Enter Room Number to cancel: ");
                    boolean canceled = service.cancelBooking(roomNumber);
                    System.out.println(canceled ? "🗑 Booking canceled!" : "⚠ No booking found!");
                }
                case 4 -> service.viewReservations();
                case 5 -> {
                    int roomNumber = InputUtil.getInt("Enter Room Number: ");
                    boolean available = service.checkAvailability(roomNumber);
                    System.out.println(available ? "✅ Room is available." : "❌ Room is not available.");
                }
                case 6 -> {
                    running = false;
                    System.out.println("👋 Exiting... Thank you!");
                }
                default -> System.out.println("❌ Invalid option!");
            }
        }
    }
}