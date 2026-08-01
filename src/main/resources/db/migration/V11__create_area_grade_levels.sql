-- V11__create_area_grade_levels.sql

CREATE TABLE IF NOT EXISTS area_grade_levels(
    id BIGINT PRIMARY KEY,

    area_id BIGINT NOT NULL REFERENCES curricular_areas(id) ON DELETE CASCADE,
    grade_level_id BIGINT NOT NULL REFERENCES grade_levels(id) ON DELETE CASCADE,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_area_grade UNIQUE (area_id, grade_level_id)

);

CREATE INDEX IF NOT EXISTS idx_agl_area_id ON area_grade_levels (area_id);
CREATE INDEX IF NOT EXISTS idx_agl_grade_level_id ON area_grade_levels (grade_level_id);