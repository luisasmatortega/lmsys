-- V6__create_approach_related_tables

CREATE TABLE IF NOT EXISTS approach_values(
    id BIGINT PRIMARY KEY,
    approach_id BIGINT NOT NULL REFERENCES approaches(id) ON DELETE CASCADE,
    name TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_value_per_approach UNIQUE (approach_id, name)
);


CREATE TABLE IF NOT EXISTS attitudes(
    id BIGINT PRIMARY KEY,
    approach_value_id BIGINT NOT NULL REFERENCES approach_values(id) ON DELETE CASCADE,

    description TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE IF NOT EXISTS observable_behaviours (
    id BIGINT PRIMARY KEY,
    attitude_id BIGINT NOT NULL REFERENCES attitudes(id) ON DELETE CASCADE,

    description TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_approach_values_approach_id ON approach_values(approach_id);
CREATE INDEX IF NOT EXISTS idx_attitudes_approach_value_id ON attitudes(approach_value_id);
CREATE INDEX IF NOT EXISTS idx_observable_behaviours_attitude_id ON observable_behaviours(attitude_id);


