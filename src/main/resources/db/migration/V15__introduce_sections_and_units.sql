-- V15__introduce_sections_and_units.sql

CREATE TABLE IF NOT EXISTS sections (
    id BIGINT PRIMARY KEY,
    school_context_id BIGINT NOT NULL REFERENCES school_contexts(id) ON DELETE CASCADE,
    grade_level_id    BIGINT NOT NULL REFERENCES grade_levels(id)    ON DELETE RESTRICT,
    name VARCHAR(10) NOT NULL, -- 'A', 'B', 'ÚNICA'
    academic_year  SMALLINT NOT NULL CHECK (academic_year BETWEEN 2000 AND 2100), -- e.g., 2026
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_section_per_school_grade_year
        UNIQUE (school_context_id, grade_level_id, name, academic_year)
);

CREATE INDEX IF NOT EXISTS idx_sections_school_context_id ON sections(school_context_id);
CREATE INDEX IF NOT EXISTS idx_sections_grade_level_id ON sections(grade_level_id);
CREATE INDEX IF NOT EXISTS idx_sections_academic_year ON sections(academic_year);
