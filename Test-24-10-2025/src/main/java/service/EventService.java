package service;

import entities.Event;
import repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    @Autowired private EventRepository eventRepo;

    public List<Event> listAll() { return eventRepo.findAll(); }
    public Optional<Event> findById(Long id) { return eventRepo.findById(id); }
    public Event create(Event e) { return eventRepo.save(e); }

    public Event update(Long id, Event updated) {
        Event e = eventRepo.findById(id).orElseThrow(() -> new RuntimeException("Evento non trovato"));
        e.setTitle(updated.getTitle());
        e.setDescription(updated.getDescription());
        e.setDate(updated.getDate());
        e.setLocation(updated.getLocation());
        e.setSeatsAvailable(updated.getSeatsAvailable());
        return eventRepo.save(e);
    }

    public void delete(Long id) { eventRepo.deleteById(id); }
}


