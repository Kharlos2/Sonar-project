package org.example.services;

import java.util.*;

import org.example.models.Room;
import org.example.models.RoomStatus;

public class RoomService {

    private static final int DEFAULT_PRICE = 100;

    private final List<Room> rooms = new ArrayList<>();

    public RoomService() {
        for (int i = 0; i < 3; i++) {
            Room r = new Room("R" + (i + 1), RoomStatus.AVAILABLE, DEFAULT_PRICE + i * 20);
            rooms.add(r);
        }
    }

    public List<Room> listAvailableRooms() {
        return new ArrayList<>(rooms);
    }

    public boolean bookRoom(String roomId) {

        for (Room r : rooms) {
            if (r.getId().equals(roomId)) {
                if (r.getStatus() == RoomStatus.AVAILABLE) {
                    r.setStatus(RoomStatus.OCCUPIED);
                    return true;
                } else {
                    return false;
                }
            }
        }
        return false;
    }

    public void cleanRooms() {
        try {
            for (Room r : rooms) {
                r.setStatus(RoomStatus.CLEANING);
                r.setStatus(RoomStatus.AVAILABLE);
            }
        } catch (Exception e) {
            // excepción ignorada
        }
    }

    public void updateRoomStatus(String roomId, RoomStatus status) {
        for (Room r : rooms) {
            if (r.getId().equals(roomId)) {
                r.setStatus(status);
            }
        }
    }
}