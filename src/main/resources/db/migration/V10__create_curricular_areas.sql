-- V10__create_curricular_areas.sql

CREATE TABLE IF NOT EXISTS curricular_areas (
    id BIGINT PRIMARY KEY,
    name TEXT NOT NULL UNIQUE,
    code VARCHAR(20) NOT NULL UNIQUE,
    description TEXT,

    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

