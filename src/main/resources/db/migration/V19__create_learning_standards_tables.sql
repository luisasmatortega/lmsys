-- V19__create_learning_standards_tables.sql

CREATE TABLE IF NOT EXISTS area_learning_standards (
    id BIGINT PRIMARY KEY,

    area_competence_id BIGINT NOT NULL REFERENCES area_competences(id) ON DELETE CASCADE,

    level SMALLINT NOT NULL CHECK (level BETWEEN 1 AND 8),
    ciclo VARCHAR(10),

    description TEXT NOT NULL,

    created_at         TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_learning_standar_per_competence_level UNIQUE (area_competence_id, level),

    CONSTRAINT area_standard_level_ciclo_consistency CHECK (
        (level = 8 AND ciclo IS NULL)
        OR (level BETWEEN 1 AND 7 AND ciclo IS NOT NULL)
    )
);

CREATE INDEX IF NOT EXISTS idx_area_learning_standards_area_competence_id
ON area_learning_standards(area_competence_id);

CREATE TABLE IF NOT EXISTS transversal_learning_standards (
    id BIGINT PRIMARY KEY,
    transversal_competence_id BIGINT NOT NULL REFERENCES transversal_competences(id) ON DELETE CASCADE,

    level SMALLINT NOT NULL CHECK (level BETWEEN 1 AND 8),
    ciclo VARCHAR(10),
    description TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_transversal_standard_per_competence_level
    UNIQUE (transversal_competence_id, level),

    CONSTRAINT transversal_standard_level_ciclo_consistency CHECK (
        (level = 8 AND ciclo IS NULL)
        OR (level BETWEEN 1 AND 7 AND ciclo IS NOT NULL)
    )
);

CREATE INDEX IF NOT EXISTS idx_transversal_learning_standards_transversal_competence_id
    ON transversal_learning_standards(transversal_competence_id);
