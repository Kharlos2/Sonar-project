package org.example.services;

import org.example.models.RoomStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class RoomServiceTest {

    private RoomService service;

    @BeforeEach
    void setUp() {
        service = new RoomService();
    }

    @Test
    void list_available_rooms() {
        assertEquals(3, service.listAvailableRooms().size());
    }

    @Test
    void book_room_success() {
        boolean result = service.bookRoom("R1");
        assertTrue(result);
        assertEquals(3, service.listAvailableRooms().size());
    }


    @Test
    void book_room_already_occupied() {
        service.updateRoomStatus("R2", RoomStatus.OCCUPIED);
        boolean result = service.bookRoom("R2");
        assertFalse(result);
    }

    @Test
    void book_room_not_found() {
        boolean result = service.bookRoom("RX");
        assertFalse(result);
    }

    @Test
    void cleanRooms_sets_all_rooms_available_after_mixed_states() {
        service.updateRoomStatus("R1", RoomStatus.OCCUPIED);
        service.updateRoomStatus("R2", RoomStatus.CLEANING);
        service.updateRoomStatus("R3", RoomStatus.OCCUPIED);

        service.cleanRooms();

        assertEquals(3, service.listAvailableRooms().size());
        assertTrue(service.listAvailableRooms().stream().allMatch(r -> r.getStatus() == RoomStatus.AVAILABLE));
    }
    @Test
    void cleanRooms_idempotent_when_all_already_available() {
        service.cleanRooms();

        assertTrue(service.listAvailableRooms().stream().allMatch(r -> r.getStatus() == RoomStatus.AVAILABLE));
    }
}