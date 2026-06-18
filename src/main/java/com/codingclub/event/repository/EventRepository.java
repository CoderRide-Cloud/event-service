package com.codingclub.event.repository;

import com.codingclub.event.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByIsFeaturedTrue();
    List<Event> findByIsUpcomingTrue();
}
