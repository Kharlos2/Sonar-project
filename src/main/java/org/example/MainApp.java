package org.example;

import org.example.services.RoomService;
import org.example.services.BookingManager;
import org.example.Models.Room;

public class MainApp {
    public static void main(String[] args) {
        RoomService service = new RoomService();
        BookingManager manager = new BookingManager(service);

        System.out.println("Starting app...");

        System.out.println("Available before: " + service.listAvailableRooms().size());

        // Smell 1: uso de id hardcodeado (intencional)
        boolean booked = service.bookRoom("R1", "Alice", 2);
        System.out.println("Booked R1 via service: " + booked);

        if (!service.listAvailableRooms().isEmpty()) {
            Room r = service.listAvailableRooms().get(0);
            String b1 = manager.createBooking(r, "Alex", 3);
            System.out.println("Booking created: " + b1);
            String b2 = manager.createBooking(r, "Carlos", 1);
            System.out.println("Second booking created: " + b2);
            if (b2 != null) {
                manager.cancelBooking(b2);
                System.out.println("Cancelled booking: " + b2);
            }
        }

        System.out.println("List bookings: " + manager.listBookings());

        service.cleanRooms();

        System.out.println("Available after: " + service.listAvailableRooms().size());

        // TODO: todo para code smell
    }
}