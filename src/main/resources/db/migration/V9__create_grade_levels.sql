-- V9__create_grade_levels.sql

CREATE TABLE IF NOT EXISTS grade_levels (
    id BIGINT PRIMARY KEY,

    level VARCHAR(20) NOT NULL CHECK(level IN ('EARLY_YEARS', 'PRIMARY', 'SECONDARY')),
    year_group SMALLINT NOT NULL,
    cycle VARCHAR(10),
    display_name TEXT NOT NULL,


    created_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_year_group UNIQUE (level, year_group)
);

