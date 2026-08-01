-- V20__create_performances_tables.sql

CREATE TABLE IF NOT EXISTS area_performances (
    id BIGINT PRIMARY KEY,

    area_competence_id BIGINT NOT NULL REFERENCES area_competences(id) ON DELETE CASCADE,
    grade_level_id BIGINT NOT NULL REFERENCES grade_levels(id) ON DELETE RESTRICT,

    description TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE INDEX IF NOT EXISTS idx_area_performances_area_competence_id
    ON area_performances(area_competence_id);
CREATE INDEX IF NOT EXISTS idx_area_performances_grade_level_id
    ON area_performances(grade_level_id);

CREATE TABLE IF NOT EXISTS transversal_performances (
    id BIGINT PRIMARY KEY,
    transversal_competence_id BIGINT NOT NULL REFERENCES transversal_competences(id) ON DELETE CASCADE,
    grade_level_id BIGINT REFERENCES grade_levels(id) ON DELETE RESTRICT,

    description TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_transversal_performances_transversal_competence_id
    ON transversal_performances(transversal_competence_id);
CREATE INDEX IF NOT EXISTS idx_transversal_performances_grade_level_id
    ON transversal_performances(grade_level_id);