package com.codingclub.event.service;

import com.codingclub.common.event.EventCreatedEvent;
import com.codingclub.common.exception.ResourceNotFoundException;
import com.codingclub.event.model.Event;
import com.codingclub.event.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private KafkaTemplate<String, EventCreatedEvent> kafkaTemplate;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public List<Event> getFeaturedEvents() {
        return eventRepository.findByIsFeaturedTrue();
    }

    public List<Event> getUpcomingEvents() {
        return eventRepository.findByIsUpcomingTrue();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with ID: " + id));
    }

    public Event createEvent(Long createdBy, Event event) {
        event.setCreatedBy(createdBy);
        Event savedEvent = eventRepository.save(event);
        
        // Publish event to Kafka
        EventCreatedEvent message = EventCreatedEvent.builder()
                .eventId(savedEvent.getId())
                .title(savedEvent.getTitle())
                .createdBy(savedEvent.getCreatedBy())
                .eventDate(savedEvent.getEventDate())
                .build();
                
        kafkaTemplate.send("event-created-topic", String.valueOf(savedEvent.getId()), message);
        
        return savedEvent;
    }

    public Event updateEvent(Long id, Event updatedData) {
        Event existingEvent = getEventById(id);
        
        if (updatedData.getTitle() != null) existingEvent.setTitle(updatedData.getTitle());
        if (updatedData.getDescription() != null) existingEvent.setDescription(updatedData.getDescription());
        if (updatedData.getEventDate() != null) existingEvent.setEventDate(updatedData.getEventDate());
        if (updatedData.getLocation() != null) existingEvent.setLocation(updatedData.getLocation());
        if (updatedData.getImageUrl() != null) existingEvent.setImageUrl(updatedData.getImageUrl());
        if (updatedData.getRegistrationUrl() != null) existingEvent.setRegistrationUrl(updatedData.getRegistrationUrl());
        if (updatedData.getIsFeatured() != null) existingEvent.setIsFeatured(updatedData.getIsFeatured());
        if (updatedData.getIsUpcoming() != null) existingEvent.setIsUpcoming(updatedData.getIsUpcoming());
        
        return eventRepository.save(existingEvent);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public Event setFeatured(Long id, Boolean isFeatured) {
        Event event = getEventById(id);
        event.setIsFeatured(isFeatured);
        return eventRepository.save(event);
    }
}
