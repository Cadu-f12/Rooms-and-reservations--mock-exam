CREATE TABLE reserve (
                         id BIGSERIAL PRIMARY KEY ,
                         responsible TEXT NOT NULL,
                         email TEXT NOT NULL,
                         participants_quantity INTEGER NOT NULL,
                         start_time TIMESTAMP NOT NULL,
                         end_time TIMESTAMP NOT NULL,
                         purpose VARCHAR(128) NOT NULL,
                         status SMALLINT NOT NULL,
                         room_id BIGINT REFERENCES room(id) NOT NULL
);
