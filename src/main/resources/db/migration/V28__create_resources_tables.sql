-- V28__create_resources_tables.sql

CREATE TABLE IF NOT EXISTS resources (
    id BIGSERIAL PRIMARY KEY,

    name TEXT NOT NULL UNIQUE,
    description TEXT,
    resource_type VARCHAR(30) NOT NULL DEFAULT 'OTHER'
    CHECK (resource_type IN ('WEBSITE', 'VIDEO', 'DOCUMENT', 'TOOL', 'SPACE', 'TECHNIQUE', 'OTHER')),
    url TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE IF NOT EXISTS lesson_plan_resources (
    id BIGINT PRIMARY KEY,

    lesson_plan_id  BIGINT NOT NULL REFERENCES lesson_plans(id) ON DELETE CASCADE,
    resource_id BIGINT NOT NULL REFERENCES resources(id) ON DELETE RESTRICT,
    is_selected BOOLEAN,
    notes TEXT,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT unique_resource_per_lesson_plan UNIQUE (lesson_plan_id, resource_id)
);

CREATE INDEX IF NOT EXISTS idx_lpr_lesson_plan_id ON lesson_plan_resources(lesson_plan_id);
CREATE INDEX IF NOT EXISTS idx_lpr_resource_id    ON lesson_plan_resources(resource_id);