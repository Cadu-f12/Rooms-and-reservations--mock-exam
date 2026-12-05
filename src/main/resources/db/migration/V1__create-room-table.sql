CREATE TABLE room (
    id BIGSERIAL PRIMARY KEY,
    name TEXT NOT NULL,
    location TEXT NOT NULL,
    maximum_capacity INTEGER NOT NULL,
    is_available BOOLEAN DEFAULT TRUE NOT NULL
);
