package org.example.models;

public class Room {

    private String id;
    private RoomStatus status;
    private int price;

    public Room(String id, RoomStatus s, int p) {
        this.id = id;
        this.status = s;
        this.price = p;
    }

    public String getId() {
        return id;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus s) {
        this.status = s;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}