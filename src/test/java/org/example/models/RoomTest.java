package org.example.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RoomTest {

    @Test
    void testRoomCreation() {
        Room room = new Room("101", RoomStatus.AVAILABLE, 100);
        assertEquals("101", room.getId());
        assertEquals(RoomStatus.AVAILABLE, room.getStatus());
        assertEquals(100, room.getPrice());
    }

    @Test
    void testSetStatus() {
        Room room = new Room("102", RoomStatus.AVAILABLE, 150);
        room.setStatus(RoomStatus.OCCUPIED);
        assertEquals(RoomStatus.OCCUPIED, room.getStatus());
    }

    @Test
    void testSetPrice() {
        Room room = new Room("103", RoomStatus.AVAILABLE, 200);
        room.setPrice(250);
        assertEquals(250, room.getPrice());
    }
    
}