package controller;

import entities.Booking;
import service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    @Autowired private BookingService bookingService;

    @PostMapping("/{eventId}")
    public ResponseEntity<?> book(@PathVariable Long eventId,
                                  @RequestParam(required = false) Long userId,
                                  @RequestParam(defaultValue = "1") int seats) {
        try {
            Booking b = bookingService.bookEvent(eventId, userId, seats);
            return ResponseEntity.status(201).body(b);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(409).body(ex.getMessage());
        }
    }
}


