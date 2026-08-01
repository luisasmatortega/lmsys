-- V12__split_competences_into_area_and_transversal.sql

CREATE TABLE IF NOT EXISTS transversal_competences (
    id BIGINT PRIMARY KEY,

    description TEXT NOT NULL UNIQUE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE IF NOT EXISTS area_competences (
    id BIGINT PRIMARY KEY,

    area_id BIGINT NOT NULL REFERENCES curricular_areas(id) ON DELETE RESTRICT,
    description TEXT NOT NULL UNIQUE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_competence_per_area UNIQUE (area_id, description)
);

CREATE INDEX IF NOT EXISTS idx_area_competences_area_id on area_competences(area_id);

DROP TABLE IF EXISTS lesson_plan_competences CASCADE;

DROP TABLE IF EXISTS competences CASCADE;