package hotelmanagrment.model;

public class Room {
    private int roomNumber;
    private String type; // Single, Double, Suite
    private boolean available;

    public Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.available = true; // by default available
    }

    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Room{" +
                "Number=" + roomNumber +
                ", Type='" + type + '\'' +
                ", Available=" + (available ? "Yes" : "No") +
                '}';
    }
}
