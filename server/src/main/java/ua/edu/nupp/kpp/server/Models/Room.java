package ua.edu.nupp.kpp.server.Models;

public class Room {
    private Long id;
    private String roomNumber;
    private String category;
    private int floor;
    private String equipment;

    public Room() {}

    public Room(Long id, String roomNumber, String category, int floor, String equipment) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.category = category;
        this.floor = floor;
        this.equipment = equipment;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }
    public String getEquipment() { return equipment; }
    public void setEquipment(String equipment) { this.equipment = equipment; }
}