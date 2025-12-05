package com.example.project.crud2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/events")
@CrossOrigin(allowedHeaders = "*")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping("/create")
    public String createEvent(@RequestBody EventDTO eventDTO) {
        return eventService.createEvent(eventDTO);
    }

    @PutMapping("/update/{id}")
    public String updateEvent(@PathVariable Long id, @RequestBody EventDTO eventDTO) {
        return eventService.updateEvent(id, eventDTO);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        return eventService.deleteEvent(id);
    }

    @GetMapping("/get/{id}")
    public Optional<Event> getEvent(@PathVariable Long id) {
        return eventService.getEvent(id);
    }

    
    @GetMapping("/all")
    public Page<Event> getAllEvents(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "5") int size) {
        return eventService.getAllEvents(PageRequest.of(page, size));
    }

    @GetMapping("/byUser/{userID}")
    public Page<Event> getEventsByUser(@PathVariable Long userID,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "5") int size) {
        return eventService.getEventsByUserID(userID, PageRequest.of(page, size));
    }

    @GetMapping("/byCategory/{category}")
    public Page<Event> getEventsByCategory(@PathVariable String category,
                                           @RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "5") int size) {
        return eventService.getEventsByCategory(category, PageRequest.of(page, size));
    }

    @GetMapping("/startsWith/{prefix}")
    public List<Event> getEventsStartingWith(@PathVariable String prefix) {
        return eventService.getEventsStartingWith(prefix);
    }

    @GetMapping("/endsWith/{suffix}")
    public List<Event> getEventsEndingWith(@PathVariable String suffix) {
        return eventService.getEventsEndingWith(suffix);
    }

    @GetMapping("/contains/{keyword}")
    public List<Event> getEventsContaining(@PathVariable String keyword) {
        return eventService.getEventsContaining(keyword);
    }
}
