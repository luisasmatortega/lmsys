-- V8__create_lesson_plan_observable_behaviours.sql

CREATE TABLE IF NOT EXISTS lesson_plan_observable_behaviours (
    id BIGINT PRIMARY KEY,
    lesson_plan_id BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
    observable_behaviour_id BIGINT NOT NULL REFERENCES observable_behaviours(id) ON DELETE RESTRICT,
    notes TEXT,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_behaviour_per_lesson_plan UNIQUE (lesson_plan_id, observable_behaviour_id)
);

CREATE INDEX IF NOT EXISTS idx_lpob_lesson_plan_id ON lesson_plan_observable_behaviours(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lpob_observable_behaviour_id ON lesson_plan_observable_behaviours(observable_behaviour_id);