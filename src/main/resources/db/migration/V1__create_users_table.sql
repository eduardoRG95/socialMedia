CREATE TABLE users (
       id BIGSERIAL PRIMARY KEY,
       full_name VARCHAR(255) NOT NULL,
       email VARCHAR(255) NOT NULL UNIQUE,
       nickname VARCHAR(50),
       birth_date DATE NOT NULL,
       password VARCHAR(128) NOT NULL,
       profile_image VARCHAR(512),
       created_at TIMESTAMP NOT NULL DEFAULT NOW()
);