package com.example.project.crud2;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface EventService {
    String createEvent(EventDTO eventDTO);
    String updateEvent(Long eventID, EventDTO eventDTO);
    String deleteEvent(Long eventID);
    Optional<Event> getEvent(Long eventID);
    
    
    Page<Event> getAllEvents(Pageable pageable);
    Page<Event> getEventsByUserID(Long userID, Pageable pageable);
    Page<Event> getEventsByCategory(String category, Pageable pageable);

    
    List<Event> getEventsStartingWith(String prefix);
    List<Event> getEventsEndingWith(String suffix);
    List<Event> getEventsContaining(String keyword);
}
