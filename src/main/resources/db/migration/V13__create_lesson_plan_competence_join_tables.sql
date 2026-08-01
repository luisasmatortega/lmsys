-- V13__create_lesson_plan_competence_join_tables.sql

CREATE TABLE IF NOT EXISTS lesson_plan_area_competences (
    id BIGINT PRIMARY KEY,

    lesson_plan_id BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
    area_competence_id BIGINT NOT NULL REFERENCES curricular_areas(id) ON DELETE RESTRICT,
    custom_evidence TEXT,
    is_developed BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_area_competence_per_lesson_plan UNIQUE (lesson_plan_id, area_competence_id)
);

CREATE INDEX IF NOT EXISTS idx_lpac_lesson_plan_id ON lesson_plan_area_competences(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lpac_area_competence_id ON lesson_plan_area_competences(area_competence_id);

CREATE TABLE IF NOT EXISTS lesson_plan_transversal_competences (
    id BIGINT PRIMARY KEY,

    lesson_plan_id BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
    transversal_competence_id BIGINT NOT NULL REFERENCES transversal_competences(id) ON DELETE RESTRICT,
    custom_evidence TEXT,
    is_developed BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_transversal_competences_per_lesson_plan UNIQUE (lesson_plan_id, transversal_competence_id)
);

CREATE INDEX IF NOT EXISTS idx_lptc_lesson_plan_id ON lesson_plan_area_competences(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lptc_transversal_competence_id ON lesson_plan_transversal_competences(transversal_competence_id);