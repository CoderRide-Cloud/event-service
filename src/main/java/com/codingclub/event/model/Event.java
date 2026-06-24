package com.codingclub.event.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Data
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "event_date")
    @JsonAlias({"startDate", "eventDate"})
    private LocalDateTime eventDate;

    private String location;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "registration_url")
    private String registrationUrl;

    @Column(name = "is_featured")
    private Boolean isFeatured = false;

    @Column(name = "is_upcoming")
    private Boolean isUpcoming = true;

    @Column(name = "created_by")
    private Long createdBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
