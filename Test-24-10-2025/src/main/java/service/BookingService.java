package service;

import entities.Booking;
import entities.Event;
import entities.User;
import repositories.BookingRepository;
import repositories.EventRepository;
import repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {
    @Autowired private BookingRepository bookingRepo;
    @Autowired private EventRepository eventRepo;
    @Autowired private UserRepository userRepo;

    @Transactional
    public Booking bookEvent(Long eventId, Long userId, int seats) {
        Event event = eventRepo.findById(eventId).orElseThrow(() -> new RuntimeException("Evento non trovato"));
        if (event.getSeatsAvailable() < seats) throw new RuntimeException("Posti insufficienti");

        event.setSeatsAvailable(event.getSeatsAvailable() - seats);
        eventRepo.save(event);

        Booking b = new Booking();
        if (userId != null) {
            User u = userRepo.findById(userId).orElse(null);
            b.setUser(u);
        }
        b.setEvent(event);
        b.setSeats(seats);
        return bookingRepo.save(b);
    }
}


