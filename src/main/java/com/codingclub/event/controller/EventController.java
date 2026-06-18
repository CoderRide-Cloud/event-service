package com.codingclub.event.controller;

import com.codingclub.common.exception.UnauthorizedException;
import com.codingclub.event.model.Event;
import com.codingclub.event.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents(
            @RequestParam(required = false) Boolean upcomingOnly,
            @RequestParam(required = false) Boolean featuredOnly) {
        
        if (Boolean.TRUE.equals(upcomingOnly)) {
            return ResponseEntity.ok(eventService.getUpcomingEvents());
        }
        if (Boolean.TRUE.equals(featuredOnly)) {
            return ResponseEntity.ok(eventService.getFeaturedEvents());
        }
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @PostMapping
    public ResponseEntity<Event> createEvent(
            @RequestHeader("X-User-Id") String userIdHeader,
            @RequestHeader("X-User-Role") String userRole,
            @RequestBody Event event) {
        
        if (!"ADMIN".equals(userRole) && !"LEAD".equals(userRole)) {
            throw new UnauthorizedException("Admin or Lead access required");
        }
        
        Long createdBy = Long.valueOf(userIdHeader);
        return ResponseEntity.ok(eventService.createEvent(createdBy, event));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(
            @RequestHeader("X-User-Role") String userRole,
            @PathVariable Long id,
            @RequestBody Event event) {
        
        if (!"ADMIN".equals(userRole) && !"LEAD".equals(userRole)) {
            throw new UnauthorizedException("Admin or Lead access required");
        }
        
        return ResponseEntity.ok(eventService.updateEvent(id, event));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(
            @RequestHeader("X-User-Role") String userRole,
            @PathVariable Long id) {
        
        if (!"ADMIN".equals(userRole) && !"LEAD".equals(userRole)) {
            throw new UnauthorizedException("Admin or Lead access required");
        }
        
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }
}
