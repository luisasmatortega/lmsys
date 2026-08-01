CREATE TABLE IF NOT EXISTS learning_units (

    id BIGINT PRIMARY KEY,
    academic_period_id BIGINT NOT NULL REFERENCES academic_periods(id) ON DELETE CASCADE,
    area_id BIGINT NOT NULL REFERENCES curricular_areas(id) ON DELETE RESTRICT,

    unit_number SMALLINT NOT NULL CHECK (unit_number BETWEEN 1 AND 12),
    title TEXT NOT NULL,
    significant_situation TEXT,
    duration_weeks SMALLINT CHECK (duration_weeks BETWEEN 1 AND 10),
    start_date DATE,
    end_date DATE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_unit_per_period_area UNIQUE (academic_period_id, area_id, unit_number),
    CONSTRAINT valid_unit_dates CHECK (
        start_date IS NULL OR end_date IS NULL OR start_date >= end_date
    )
);

CREATE INDEX IF NOT EXISTS idx_learning_units_academic_period_id ON learning_units(academic_period_id);
CREATE INDEX IF NOT EXISTS idx_learning_units_area_id ON learning_units(area_id);

ALTER TABLE lesson_plans
ADD COLUMN IF NOT EXISTS learning_unit_id BIGINT
REFERENCES learning_units (id) ON DELETE SET NULL;

CREATE INDEX IF NOT EXISTS idx_lesson_plans_learning_unit_id ON lesson_plans (learning_unit_id);