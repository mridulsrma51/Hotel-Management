package hotelmanagrment.model;

public class Reservation {
    private int roomNumber;
    private String guestName;

    public Reservation(int roomNumber, String guestName) {
        this.roomNumber = roomNumber;
        this.guestName = guestName;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getGuestName() { return guestName; }

    @Override
    public String toString() {
        return "Reservation{" +
                "RoomNumber=" + roomNumber +
                ", Guest='" + guestName + '\'' +
                '}';
    }
}
