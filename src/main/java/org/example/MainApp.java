package org.example;

import org.example.services.RoomService;
import org.example.services.BookingManager;
import org.example.models.Room;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainApp {
    private static final Logger log = LoggerFactory.getLogger(MainApp.class);

    public static void main(String[] args) {
        RoomService service = new RoomService();
        BookingManager manager = new BookingManager(service);
        
        log.info("Starting app...");

        log.info("Available before: {}", service.listAvailableRooms().size());

        boolean booked = service.bookRoom("R1");
        log.info("Booked R1 via service: {}", booked);

        if (!service.listAvailableRooms().isEmpty()) {
            Room r = service.listAvailableRooms().get(0);
            String b1 = manager.createBooking(r);
            log.info("Booking created: {}", b1);
            String b2 = manager.createBooking(r);
            log.info("Second booking created: {}", b2);
            if (b2 != null) {
                manager.cancelBooking(b2);
                log.info("Cancelled booking: {}", b2);
            }
        }

        log.info("List bookings: {}", manager.listBookings());

        service.cleanRooms();

        log.info("Available after: {}", service.listAvailableRooms().size());
    }
}