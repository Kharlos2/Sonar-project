package org.example.Models;

import org.example.Models.RoomStatus;

public class Room {

    private String id;
    private RoomStatus status;

    public int price;

    private String hidden = "secret";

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

    // redundante
    public int getPrice() {
        return price;
    }
}