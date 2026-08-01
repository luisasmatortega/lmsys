-- V7__create_lesson_plan_approaches.sql

CREATE TABLE IF NOT EXISTS lesson_plan_approaches (
       id BIGINT PRIMARY KEY ,
       lesson_plan_id BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
       approach_id BIGINT NOT NULL REFERENCES approaches(id) ON DELETE RESTRICT ,
       is_developed BOOLEAN NOT NULL DEFAULT FALSE,

       created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
       updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

       CONSTRAINT unique_lesson_plan_approach UNIQUE (lesson_plan_id, approach_id)
);

CREATE INDEX IF NOT EXISTS idx_lpa_lesson_plan_id ON lesson_plan_approaches(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lpa_approach_id ON lesson_plan_approaches(approach_id);