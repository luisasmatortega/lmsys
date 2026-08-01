-- V18__create_skills_tables.sql

CREATE TABLE IF NOT EXISTS area_skills (
    id BIGINT PRIMARY KEY,
    area_competence_id BIGINT NOT NULL REFERENCES area_competences(id) ON DELETE CASCADE,
    name TEXT NOT NULL,
    description TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_area_skill_per_competence UNIQUE (area_competence_id, name)
);

CREATE INDEX IF NOT EXISTS idx_area_skills_area_competence_id ON area_skills (area_competence_id);

CREATE TABLE IF NOT EXISTS transversal_skills (
    id BIGINT PRIMARY KEY,
    transversal_competence_id BIGINT NOT NULL REFERENCES transversal_competences(id) ON DELETE CASCADE,
    name TEXT NOT NULL,
    description TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_transversal_skill_per_competence UNIQUE (transversal_competence_id, name)
);

CREATE INDEX IF NOT EXISTS idx_transversal_skills_transversal_competence_id
    ON transversal_skills (transversal_competence_id);