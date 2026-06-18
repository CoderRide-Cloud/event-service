CREATE TABLE IF NOT EXISTS events (
    id BIGSERIAL PRIMARY KEY,
    created_by BIGINT NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    event_date TIMESTAMP NOT NULL,
    location VARCHAR(255),
    image_url VARCHAR(255),
    registration_url VARCHAR(255),
    is_featured BOOLEAN DEFAULT FALSE,
    is_upcoming BOOLEAN DEFAULT TRUE
);
