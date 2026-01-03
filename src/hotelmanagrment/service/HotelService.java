package hotelmanagrment.service;

import java.util.HashMap;
import java.util.Map;

import hotelmanagrment.model.Reservation;
import hotelmanagrment.model.Room;

public class HotelService {
    private Map<Integer, Room> rooms = new HashMap<>();
    private Map<Integer, Reservation> reservations = new HashMap<>();

    // Initialize hotel with some rooms
    public HotelService() {
        rooms.put(101, new Room(101, "Single"));
        rooms.put(102, new Room(102, "Single"));
        rooms.put(201, new Room(201, "Double"));
        rooms.put(202, new Room(202, "Double"));
        rooms.put(301, new Room(301, "Suite"));
    }

    // Show all rooms
    public void showRooms() {
        for (Room room : rooms.values()) {
            System.out.println(room);
        }
    }

    // Book room
    public boolean bookRoom(int roomNumber, String guestName) {
        Room room = rooms.get(roomNumber);
        if (room != null && room.isAvailable()) {
            room.setAvailable(false);
            reservations.put(roomNumber, new Reservation(roomNumber, guestName));
            return true;
        }
        return false;
    }

    // Cancel booking
    public boolean cancelBooking(int roomNumber) {
        Reservation reservation = reservations.remove(roomNumber);
        if (reservation != null) {
            Room room = rooms.get(roomNumber);
            if (room != null) room.setAvailable(true);
            return true;
        }
        return false;
    }

    // View reservations
    public void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("⚠ No reservations found!");
            return;
        }
        for (Reservation res : reservations.values()) {
            System.out.println(res);
        }
    }

    // Check availability
    public boolean checkAvailability(int roomNumber) {
        Room room = rooms.get(roomNumber);
        return room != null && room.isAvailable();
    }
}
