package com.codingclub.event.service;

import com.codingclub.common.event.EventCreatedEvent;
import com.codingclub.event.model.Event;
import com.codingclub.event.repository.EventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private KafkaTemplate<String, EventCreatedEvent> kafkaTemplate;

    @InjectMocks
    private EventService eventService;

    private Event testEvent;

    @BeforeEach
    void setUp() {
        testEvent = new Event();
        testEvent.setId(10L);
        testEvent.setTitle("Hackathon 2026");
        testEvent.setEventDate(LocalDateTime.now().plusDays(5));
    }

    @Test
    void testCreateEvent_PublishesToKafka() {
        // Arrange
        when(eventRepository.save(any(Event.class))).thenReturn(testEvent);

        Event inputEvent = new Event();
        inputEvent.setTitle("Hackathon 2026");

        // Act
        Event result = eventService.createEvent(5L, inputEvent);

        // Assert
        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals(5L, result.getCreatedBy());

        // Verify Kafka publish
        ArgumentCaptor<EventCreatedEvent> eventCaptor = ArgumentCaptor.forClass(EventCreatedEvent.class);
        verify(kafkaTemplate, times(1)).send(eq("event-created-topic"), eq("10"), eventCaptor.capture());

        EventCreatedEvent capturedEvent = eventCaptor.getValue();
        assertEquals(10L, capturedEvent.getEventId());
        assertEquals("Hackathon 2026", capturedEvent.getTitle());
        assertEquals(5L, capturedEvent.getCreatedBy());
    }

    @Test
    void testSetFeatured() {
        when(eventRepository.findById(10L)).thenReturn(java.util.Optional.of(testEvent));
        when(eventRepository.save(any(Event.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Event result = eventService.setFeatured(10L, true);

        assertTrue(result.getIsFeatured());
        verify(eventRepository, times(1)).save(testEvent);
    }
}
