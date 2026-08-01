-- V27__create_session_outlines.sql

CREATE TABLE IF NOT EXISTS session_outlines (
    id BIGINT PRIMARY KEY,
    learning_unit_id BIGINT NOT NULL REFERENCES learning_units(id) ON DELETE CASCADE,
    session_number SMALLINT NOT NULL CHECK (session_number BETWEEN 1 AND 40),
    title TEXT NOT NULL,
    description TEXT,

    -- link to the concrete lesson_plan that materializes this outline.
    -- the outline is still just a plan; not yet written up as a full lesson.
    lesson_plan_id BIGINT REFERENCES lesson_plans(id) ON DELETE SET NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_session_number_per_unit UNIQUE (learning_unit_id, session_number),
    CONSTRAINT unique_lesson_plan_per_outline UNIQUE (lesson_plan_id)
);

CREATE INDEX IF NOT EXISTS idx_session_outlines_learning_unit_id ON session_outlines(learning_unit_id);
CREATE INDEX IF NOT EXISTS idx_session_outlines_lesson_plan_id ON session_outlines(lesson_plan_id);
