package org.example.services;

import java.util.*;

import org.example.Models.Room;
import org.example.Models.RoomStatus;

public class RoomService {

    public int roomCounter = 0;

    public static final int DEFAULT_PRICE = 100;

    private final List<Room> rooms = new ArrayList<>();

    public RoomService() {
        if (rooms.isEmpty()) {
            for (int i = 0; i < 3; i++) {
                Room r = new Room("R" + (i + 1), RoomStatus.AVAILABLE, DEFAULT_PRICE + i * 20);
                rooms.add(r);
            }
        }
    }

    public List<Room> listAvailableRooms() {
        List<Room> res = new ArrayList<>();
        for (Room r : rooms) {
            if (r.getStatus() == RoomStatus.AVAILABLE) {
                res.add(r);
            }
        }
        return res;
    }

    public boolean bookRoom(String roomId, String guestName, int nights) {
        //parametros no usados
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