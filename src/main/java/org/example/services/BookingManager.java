package org.example.services;

import java.util.*;

import org.example.models.Room;
import org.example.models.RoomStatus;

public class BookingManager {

    private final Map<String, String> bookings = new HashMap<>();
    private final RoomService roomService;

    public BookingManager(RoomService roomService) {
        this.roomService = roomService;
    }

    public String createBooking(Room room) {
        if (room == null) return null;
        // Random ID
        String id = "B" + UUID.randomUUID().toString();
        bookings.put(id, room.getId());
        if (room.getStatus() == RoomStatus.AVAILABLE) {
            roomService.updateRoomStatus(room.getId(), RoomStatus.OCCUPIED);
        }
        return id;
    }

    public boolean cancelBooking(String bookingId) {
        if (!bookings.containsKey(bookingId)) return false;
        String rid = bookings.remove(bookingId);
        roomService.updateRoomStatus(rid, RoomStatus.AVAILABLE);
        return true;
    }

    public List<String> listBookings() {
        List<String> out = new ArrayList<>();
        for (Map.Entry<String, String> e : bookings.entrySet()) {

            out.add(e.getKey() + ":" + e.getValue());
        }
        return out;
    }
}