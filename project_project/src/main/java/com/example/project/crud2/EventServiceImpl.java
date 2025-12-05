package com.example.project.crud2;

//import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;
//    @Autowired
//    private ModelMapper mm;
    
    
    @Override
    
    public String createEvent(EventDTO eventDTO) {
    	//Event event = mm.map(eventDTO, Event.class);
        Event event = new Event();
        event.setEventName(eventDTO.getEventName());
        event.setEventDate(eventDTO.getEventDate());
        event.setEventTime(eventDTO.getEventTime());
        event.setUserID(eventDTO.getUserID());
        event.setCountdownLink(eventDTO.getCountdownLink());
        event.setCustomizationOptions(eventDTO.getCustomizationOptions());
        event.setCategory(eventDTO.getCategory());
        event.setRecurring(eventDTO.isRecurring());
        eventRepository.save(event);
        return "Event created successfully";
    }

    @Override
    public String updateEvent(Long eventID, EventDTO eventDTO) {
        Optional<Event> existingEvent = eventRepository.findById(eventID);
        if (existingEvent.isPresent()) {
            Event updatedEvent = existingEvent.get();
            updatedEvent.setEventName(eventDTO.getEventName());
            updatedEvent.setEventDate(eventDTO.getEventDate());
            updatedEvent.setEventTime(eventDTO.getEventTime());
            updatedEvent.setUserID(eventDTO.getUserID());
            updatedEvent.setCountdownLink(eventDTO.getCountdownLink());
            updatedEvent.setCustomizationOptions(eventDTO.getCustomizationOptions());
            updatedEvent.setCategory(eventDTO.getCategory());
            updatedEvent.setRecurring(eventDTO.isRecurring());
            eventRepository.save(updatedEvent);
            return "Event updated successfully";
        }
        return "Event not found";
    }

    @Override
    public String deleteEvent(Long eventID) {
        if (eventRepository.existsById(eventID)) {
            eventRepository.deleteById(eventID);
            return "Event deleted successfully";
        }
        return "Event not found";
    }

    @Override
    public Optional<Event> getEvent(Long eventID) {
        return eventRepository.findById(eventID);
    }

    // Pagination
    @Override
    public Page<Event> getAllEvents(Pageable pageable) {
        return eventRepository.findAll(pageable);
    }

    @Override
    public Page<Event> getEventsByUserID(Long userID, Pageable pageable) {
        return eventRepository.findByUserID(userID, pageable);
    }

    @Override
    public Page<Event> getEventsByCategory(String category, Pageable pageable) {
        return eventRepository.findByCategory(category, pageable);
    }

   
    @Override
    public List<Event> getEventsStartingWith(String prefix) {
        return eventRepository.findByEventNameStartingWith(prefix);
    }

    @Override
    public List<Event> getEventsEndingWith(String suffix) {
        return eventRepository.findByEventNameEndingWith(suffix);
    }

    @Override
    public List<Event> getEventsContaining(String keyword) {
        return eventRepository.findByEventNameContaining(keyword);
    }
}
