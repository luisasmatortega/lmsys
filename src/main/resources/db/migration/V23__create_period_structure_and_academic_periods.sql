-- V23__create_period_structure_and_academic_periods.sql

ALTER TABLE sections
ADD COLUMN IF NOT EXISTS period_structure VARCHAR(20)
NOT NULL DEFAULT 'BIMESTRE'
CHECK (period_structure IN ('TRIMESTRE', 'BIMESTRE'));

ALTER TABLE sections ALTER COLUMN period_structure DROP DEFAULT;


CREATE TABLE IF NOT EXISTS academic_periods (
    id BIGINT PRIMARY KEY,

    section_id BIGINT NOT NULL REFERENCES sections (id) ON DELETE CASCADE,
    period_number SMALLINT NOT NULL CHECK (period_number BETWEEN 1 AND 4),
    start_date DATE,
    end_date DATE,

    created_at     TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_period_per_section UNIQUE (section_id, period_number),
    CONSTRAINT valid_period_dates CHECK (
        start_date IS NULL OR end_date IS NULL OR end_date >= start_date
    )
);

CREATE INDEX IF NOT EXISTS idx_academic_periods_section_id ON academic_periods(section_id);