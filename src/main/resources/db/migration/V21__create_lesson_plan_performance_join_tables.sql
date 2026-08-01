-- V21__create_lesson_plan_performance_join_tables.sql

CREATE TABLE IF NOT EXISTS lesson_plan_area_performances (
    id BIGINT PRIMARY KEY,
    lesson_plan_id BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
    area_performance_id BIGINT NOT NULL REFERENCES area_performances(id) ON DELETE RESTRICT,

    evaluation_criteria TEXT,
    evidence TEXT,
    notes TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_area_performance_per_lesson_plan UNIQUE (lesson_plan_id, area_performance_id)
);

CREATE INDEX IF NOT EXISTS idx_lpap_lesson_plan_id ON lesson_plan_area_performances(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lpap_area_performance_id ON lesson_plan_area_performances(area_performance_id);

CREATE TABLE IF NOT EXISTS lesson_plan_transversal_performances (
    id BIGSERIAL PRIMARY KEY,
    lesson_plan_id BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
    transversal_performance_id BIGINT NOT NULL REFERENCES transversal_performances(id) ON DELETE RESTRICT,

    evaluation_criteria TEXT,
    evidence TEXT,
    notes TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_transversal_performance_per_lesson_plan UNIQUE (lesson_plan_id, transversal_performance_id)
);

CREATE INDEX IF NOT EXISTS idx_lptp_lesson_plan_id
    ON lesson_plan_transversal_performances(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lptp_transversal_performance_id
    ON lesson_plan_transversal_performances(transversal_performance_id);