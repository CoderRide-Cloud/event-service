# 📅 Event Service

The Event Service is responsible for organizing community meetups, hackathons, and webinars within CoderRide.

## 🏗️ Architecture Flow

```mermaid
sequenceDiagram
    participant Organizer
    participant Gateway
    participant EventService
    participant NotificationService
    
    Organizer->>Gateway: POST /api/v1/events
    Gateway->>EventService: Create Event
    EventService->>EventService: Save to DB
    EventService->>NotificationService: Publish EventCreatedMessage (Kafka/RabbitMQ)
    NotificationService-->>Organizer: Email Sent to Community
```

## 🔑 Key Responsibilities
- **Event Scheduling**: Creating and managing time-sensitive events.
- **RSVPs**: Tracking attendees and waiting lists.
- **Event Messaging**: Triggering asynchronous messaging to the Notification Service when events are launched or updated.

## ⚙️ Environment Variables
Required variables in `.env`:
- `EVENT_DB_URL`
- `EVENT_DB_USERNAME`
- `EVENT_DB_PASSWORD`

## 🛠️ Tech Stack
- **Database**: PostgreSQL (`event_db`)
- **Port**: `8086`
