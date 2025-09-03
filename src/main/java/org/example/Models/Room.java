package org.example.Models;

import java.time.LocalDateTime;

public class Room {

    private Long number;
    private int bedNumber;
    private int floor;
    private RoomStatus status;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;
    private String userDocument;

    public Room(Long number, int bedNumber, int floor, RoomStatus status, LocalDateTime checkIn, LocalDateTime checkOut) {
        this.number = number;
        this.bedNumber = bedNumber;
        this.floor = floor;
        this.status = status;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Room() {
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }

    public int getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(int bedNumber) {
        this.bedNumber = bedNumber;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status) {
        this.status = status;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDateTime checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDateTime checkOut) {
        this.checkOut = checkOut;
    }
}
