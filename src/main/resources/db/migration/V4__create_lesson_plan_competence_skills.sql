-- V4__create_lesson_plan_competence_skills.sql

CREATE TABLE IF NOT EXISTS lesson_plan_competence_skills (
    id BIGSERIAL PRIMARY KEY,

    lp_competence_id BIGINT NOT NULL
    REFERENCES lesson_plan_competences(id) ON DELETE CASCADE,

    skill_id BIGINT NOT NULL
    REFERENCES skills(id) ON DELETE RESTRICT,

    is_selected BOOLEAN NOT NULL DEFAULT TRUE,

    notes TEXT,

    sort_order SMALLINT DEFAULT 1,

    created_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_skill_per_lp_competence
    UNIQUE (lp_competence_id, skill_id)
    );

CREATE INDEX idx_lpcs_lp_competence ON lesson_plan_competence_skills(lp_competence_id);
CREATE INDEX idx_lpcs_skill        ON lesson_plan_competence_skills(skill_id);