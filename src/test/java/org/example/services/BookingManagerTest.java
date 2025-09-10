package org.example.services;

import org.example.models.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class BookingManagerTest {

    private RoomService roomService;
    private BookingManager manager;

    @BeforeEach
    void setUp() {
        roomService = new RoomService();
        manager = new BookingManager(roomService);
    }


    @Test
    void create_booking_room_null() {
        Room room = null;
        String bookingId = manager.createBooking(room);
        assertNull(bookingId);
    }

    @Test
    void create_booking_room_not_available() {
        Room room = roomService.listAvailableRooms().get(0);
        roomService.bookRoom(room.getId());
        String bookingId = manager.createBooking(room);
        assertNotNull(bookingId);
        assertEquals(1, manager.listBookings().size());
        assertEquals("OCCUPIED", room.getStatus().name());
    }

    @Test
    void create_booking_room_available() {
        Room room = roomService.listAvailableRooms().get(0);
        String bookingId = manager.createBooking(room);
        assertNotNull(bookingId);
        assertEquals(1, manager.listBookings().size());
        assertEquals("OCCUPIED", room.getStatus().name());
    }

    @Test
    void cancel_booking_nonexistent() {
        boolean result = manager.cancelBooking("nonexistent");
        assertFalse(result);
    }

    @Test
    void cancel_booking_existing() {
        Room room = roomService.listAvailableRooms().get(0);
        String bookingId = manager.createBooking(room);
        boolean result = manager.cancelBooking(bookingId);
        assertTrue(result);
        assertEquals(0, manager.listBookings().size());
    }

    @Test
    void list_bookings_empty() {
        assertTrue(manager.listBookings().isEmpty());
    }

}